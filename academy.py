#!/usr/bin/env python3
"""Offline Java practice CLI. Python 3.10+, JDK 21; no Python dependencies."""
import argparse, difflib, json, pathlib, subprocess, tempfile, sys, datetime, shutil
ROOT=pathlib.Path(__file__).resolve().parent
CAT=json.loads((ROOT/'catalog.json').read_text())
PROGRESS=ROOT/'progress.json'
def load():
    return json.loads(PROGRESS.read_text()) if PROGRESS.exists() else {}
def save(p):
    tmp=PROGRESS.with_suffix('.tmp');tmp.write_text(json.dumps(p,indent=2)+'\n');tmp.replace(PROGRESS)
def item(n):
    if not 1<=n<=len(CAT): raise SystemExit('Exercise must be 1–42.')
    return CAT[n-1]
def path(e,reference=False):return ROOT/('solutions' if reference else 'src/main/java')/e['category']/(e['cls']+'.java')
def note(e):return ROOT/'lessons'/f"{e['id']:02}.md"
def status(e,p):return p.get(str(e['id']),{})
def run(e,reference=False):
    for tool in ['java','javac']:
        if not shutil.which(tool):raise SystemExit('Install JDK 21 and ensure java and javac are on PATH.')
    base=ROOT/('solutions' if reference else 'src/main/java');checks=ROOT/'checks'; p=load(); st=status(e,p)
    def record(basic,edge,passed):
        if reference:return
        st['attempts']=st.get('attempts',0)+1;st['last_score']=basic+edge;st['best_score']=max(st.get('best_score',0),basic+edge);st['passed']=passed;st['ever_passed']=st.get('ever_passed',False) or passed;st['last_attempt']=datetime.datetime.now().isoformat(timespec='seconds');p[str(e['id'])]=st;save(p)
    with tempfile.TemporaryDirectory(prefix='java-academy-') as tmp:
        inputs=[path(e,reference),base/'datastructures/ListNode.java',base/'concepts/Person.java',checks/'academy/Checks.java',checks/e['category']/(e['cls']+'Checks.java')]
        try:
            c=subprocess.run(['javac','--release','21','-encoding','UTF-8','-d',tmp,*map(str,inputs)],capture_output=True,text=True,timeout=30)
            if c.returncode:print('Compilation failed:\n'+c.stderr);record(0,0,False);return False
            r=subprocess.run(['java','-cp',tmp,e['category']+'.'+e['cls']+'Checks'],capture_output=True,text=True,timeout=15)
        except subprocess.TimeoutExpired:print('Timed out. Check loops, recursion and thread shutdown.');record(0,0,False);return False
        b=a=0; seen=set()
        for line in r.stdout.splitlines():
            if not line.startswith('ACADEMY|'):continue
            _,result,name,*detail=line.split('|',3)
            if name in seen:continue
            seen.add(name);print(f'  {result:4} {name}'+('  '+detail[0] if detail else ''))
            if result=='PASS':
                if name.startswith('basic_'):b+=1
                elif name.startswith('edge_'):a+=1
        if r.stderr:print(r.stderr)
        basic=round(40*b/e['basic']);edge=round(20*a/(e['tests']-e['basic']));passed=(b+a==e['tests'] and r.returncode==0)
        print(f'\nTests: {b+a}/{e["tests"]} | Basic: {basic}/40 | Edge: {edge}/20 | Automated score: {basic+edge}/60')
        print('All checks passed. Review complexity and code quality next.' if passed else 'Revise and retry. Use hint for guidance.')
        record(basic,edge,passed);return passed

def reset(target, clear_progress=False, yes=False):
    if target == 'all':
        exercises = CAT
    else:
        try:
            exercises = [item(int(target))]
        except ValueError:
            raise SystemExit('Reset target must be an exercise number or all.')
    p = load()
    pairs = [(path(e), ROOT/'templates'/e['category']/(e['cls']+'.java')) for e in exercises]
    for dest, template in pairs:
        if not template.is_file():
            raise SystemExit(f'Missing starter template: {template}. No files changed.')
    print(f'Reset {len(exercises)} exercise(s) to their original starter code.')
    print('Selected progress will be erased.' if clear_progress else 'Historical scores, attempts, and hints will be preserved; current PASS status will be cleared.')
    if not yes:
        try:
            confirmed = input('Continue? [y/N] ').strip().lower() in ('y', 'yes')
        except (EOFError, KeyboardInterrupt):
            confirmed = False
        if not confirmed:
            print('Reset cancelled. No files changed.')
            return 0
    backup_root = ROOT/'backups'
    backup_root.mkdir(exist_ok=True)
    backup = pathlib.Path(tempfile.mkdtemp(prefix=datetime.datetime.now().strftime('%Y%m%d-%H%M%S-'), dir=backup_root))
    for dest, template in pairs:
        if dest.exists():
            saved = backup/dest.relative_to(ROOT)
            saved.parent.mkdir(parents=True, exist_ok=True)
            shutil.copy2(dest, saved)
    if PROGRESS.exists():
        shutil.copy2(PROGRESS, backup/'progress.json')
    print('Backup:', backup.relative_to(ROOT))
    for e, (dest, template) in zip(exercises, pairs):
        dest.parent.mkdir(parents=True, exist_ok=True)
        shutil.copyfile(template, dest)
        key = str(e['id'])
        if clear_progress:
            p.pop(key, None)
        elif key in p:
            p[key]['passed'] = False
            p[key].pop('last_score', None)
    save(p)
    print(f'Restored {len(exercises)} exercise(s).')
    return 0

def main():
    parser=argparse.ArgumentParser(description=__doc__);sub=parser.add_subparsers(dest='cmd',required=True)
    for name in ['list','progress','verify-reference']:sub.add_parser(name)
    for name in ['start','test','retry','hint','solution','review','compare']:
        s=sub.add_parser(name);s.add_argument('id',type=int)
        if name=='hint':s.add_argument('--level',type=int,choices=[1,2,3])
    rs=sub.add_parser('reset', help='Restore starter code with a backup')
    rs.add_argument('target', help='Exercise number or all')
    rs.add_argument('--clear-progress', action='store_true')
    rs.add_argument('--yes', '-y', action='store_true', help='Skip confirmation')
    args=parser.parse_args()
    if args.cmd=='reset':return reset(args.target,args.clear_progress,args.yes)
    p=load()
    if args.cmd=='list':
        for e in CAT:
            st=status(e,p);mark='PASS' if st.get('passed') else 'TRY ' if st.get('attempts') else 'NEW '
            print(f'{e["id"]:02} [{mark}] {e["category"]:15} {e["title"]}')
        return 0
    if args.cmd=='progress':
        total=sum(bool(status(e,p).get('passed')) for e in CAT);attempts=sum(status(e,p).get('attempts',0) for e in CAT);xp=sum(status(e,p).get('best_score',0) for e in CAT)
        print(f'Completed {total}/42 | Attempts {attempts} | Best-score XP {xp}/{42*60}')
        for cat in dict.fromkeys(e['category'] for e in CAT):
            es=[e for e in CAT if e['category']==cat];n=sum(bool(status(e,p).get('passed')) for e in es);print(f'{cat:15} [{"#"*n+"."*(len(es)-n)}] {n}/{len(es)}'+('  Category mastered' if n==len(es) else ''))
        if total:print('Achievement: First program')
        if total==42:print('Achievement: All exercises completed')
        return 0
    if args.cmd=='verify-reference':
        results=[run(e,True) for e in CAT];return 0 if all(results) else 1
    e=item(args.id);st=status(e,p)
    if args.cmd=='start':print(note(e).read_text());print('Edit:',path(e));return 0
    if args.cmd in ('test','retry'):return 0 if run(e) else 1
    if args.cmd=='hint':
        hints=json.loads((ROOT/'hints'/f'{e["id"]:02}.json').read_text());level=args.level or min(st.get('hints',0)+1,3);st['hints']=max(level,st.get('hints',0));p[str(e['id'])]=st;save(p);print(f'Hint {level}/3: {hints[level-1]}');return 0
    if args.cmd in ('solution','compare','review'):
        if args.cmd!='review':
            st['solution_viewed']=True;p[str(e['id'])]=st;save(p)
        if args.cmd=='solution':print(path(e,True).read_text())
        elif args.cmd=='compare':print(''.join(difflib.unified_diff(path(e).read_text().splitlines(True),path(e,True).read_text().splitlines(True),fromfile='student',tofile='reference')) or 'Files identical.')
        else:
            print(note(e).read_text());print('Reference approach and original complexity notes: '+str(ROOT/'reference-notes'/f'{e["id"]:02}.md'));print('Manual review (40 points, not awarded automatically): time 15, space 10, readability 10, Java practices 5. Explain differences; identical source is not required.');print('Current automated score:',st.get('last_score','Not tested'),'/60')
        return 0
if __name__=='__main__':sys.exit(main())
