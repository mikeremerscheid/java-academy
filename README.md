# Java Academy

42 Java interview exercises from the supplied study guide, converted to an offline practice repository. Write real Java code, run tests, get hints and compare against reference implementations. No API key or Python packages required.

## Getting started

Install JDK 21 and Python 3.10+. Check `java -version`, `javac -version`, and `python3 --version`. On Windows use `py -3` instead of `python3` if needed. Open this directory in IntelliJ IDEA as a Maven project (optional). Maven dependencies need internet access on first import; the CLI does not.

```sh
python3 academy.py list
python3 academy.py start 1
```

Edit `src/main/java/strings/ReverseString.java`, then:

```sh
python3 academy.py test 1
python3 academy.py hint 1
python3 academy.py retry 1
python3 academy.py review 1
python3 academy.py solution 1
python3 academy.py compare 1
python3 academy.py progress
```

The starter methods deliberately throw UnsupportedOperationException. Replace the method bodies while retaining the signatures. A failing test is expected before implementation. Each exercise compiles independently through the CLI, so unfinished exercises do not block practice. Keep test files unchanged. `solution` and `compare` reveal answers and record that fact; no penalty is imposed. Hints are cumulative (use `--level 1`, `2`, or `3` to revisit). Start with the lesson contract, which governs executable tests if the original prompt is ambiguous.

## Feedback and scoring

- 40 points for the basic test group, 20 for the edge-case group, apportioned by passed tests and rounded independently. The CLI reports expected/actual values or exceptions. Cases are representative, not exhaustive; groups are pedagogical partitions rather than strict difficulty classifications.
- The remaining 40 points from the proposed rubric are **manual review only**: time complexity 15, space complexity 10, readability 10, Java practices 5. They are not added to automated XP. Use `review` and `compare` to assess these; code need not match the reference text.
- The dashboard shows latest completion, attempts, best automated score (XP), category completion and achievements. Progress is local in `progress.json` and excluded from Git. Tests can be repeated without penalty. Delete that file to reset progress without resetting code.
- Reference verification: `python3 academy.py verify-reference` runs the same tests against the reference classes without modifying student progress. A timeout protects the CLI against accidental infinite loops. This is not a security sandbox; run only code you trust.

## IntelliJ / JUnit

Open `pom.xml` as a Maven project with JDK 21, and run an individual test class in `src/test/java`, or use `mvn -Dtest=ReverseStringTest test` if Maven is installed. `mvn test` runs all exercises and will fail until the student implements them. Unlike the CLI, Maven compiles the whole project. JUnit adapters call the exact same assertion methods as the offline runner. Maven results do not update the CLI progress file; use the CLI to record progress.

## Layout

- `src/main/java`: 42 starter exercise classes, plus ListNode and Person helpers.
- `src/test/java`: 42 JUnit test adapters.
- `checks`: independent Java checks, runnable without Maven or JUnit.
- `lessons`: prompts, explicit input contracts and review checklists.
- `hints`: three tiers per exercise (first two are general guidance; third is the source approach).
- `solutions`: executable reference Java files; excluded from the Maven student source tree.
- `reference-notes`: original approach, source excerpts, and stated complexity where present. These are preserved for comparison, not authoritative corrected complexity analyses.

## Changes from source

The six conceptual exercises are converted into testable coding tasks (including equality, string immutability, a teaching HashMap, singleton, producer-consumer and comparator). Multi-part prompts share a file. Some method signatures and contracts are clarified: swap returns a pair; GCD returns long; factorial and Fibonacci reject out-of-range inputs; missing second-largest throws; negative rotations are allowed; stack empty operations are defined; LRU supports zero capacity; producer-consumer returns a list. ASCII and BMP limitations are documented where relevant. Some references are rewritten for boundary correctness. The original notes may describe alternative approaches, or assumptions that differ from the executable version. The source's quicksort can degrade on duplicate-heavy inputs; complexity and thread safety cannot be established by these finite tests alone. Automated AI review, JMH benchmarking, PMD/Checkstyle, and a browser dashboard are not included in this release.

## Validation

The reference and starter Java trees were compiled with JDK 21. All 225 offline reference checks passed. Maven/JUnit dependency execution was not verified in the build environment because Maven is unavailable; the adapters share the validated Java checks.

## Reset and repeat exercises

```bash
python3 academy.py reset 1
python3 academy.py reset 1 --clear-progress
python3 academy.py reset all --clear-progress
```

Reset restores pristine code from `templates/`. By default, historical XP, attempts and hints are retained, but current completion and last score are cleared. `--clear-progress` removes the selected progress entries. Confirm before resetting, or use `--yes` to bypass the prompt. Backups of existing student files and progress are stored in `backups/` under a unique timestamped directory. To undo a reset, copy the desired Java file from that backup into its original `src/main/java/` path; restoring the backed-up `progress.json` also restores the entire progress snapshot (including other exercises as of that time).
