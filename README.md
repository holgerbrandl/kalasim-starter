# kalasim starter

A template for simulation models that are built with an AI agent. You write the requirements, and the agent builds, runs and checks the model with [kalasim](https://www.kalasim.org).

It is a plain Kotlin project with Gradle and tests. The process behind it is described in [Agentic Simulation Development](https://www.kalasim.org/articles/2026-12-29-agentic-simulation-development/).

| File | Purpose |
| --- | --- |
| `REQUIREMENTS.md` | What the model has to do, and how you will check it. **Start here.** |
| `CLAUDE.md` | Rules for the agent. It has to study the kalasim repository before it writes a model. |
| `src/main/kotlin` | A small service desk as placeholder, to be replaced by your model |
| `src/test/kotlin` | Tests that every model needs |

## Quick start

You need Git, and a JDK (17 or higher) to start Gradle. Gradle downloads Java 25 if it is missing.

```bash
./gradlew test   # check the setup
./gradlew run    # run the placeholder model
```

Then open [Claude Code](https://claude.com/claude-code) in this directory.

### 1. Write the requirements

```text
Help me to complete REQUIREMENTS.md. We want to decide <how many packers to
call, every 30 minutes>. Ask me one question at a time about the process,
the objective, the constraints, and how we will notice that the model is
wrong.

Do not invent numbers. Add everything I cannot answer to "Open questions".
Do not write any code yet.
```

### 2. Build the model

```text
Build the simulation model described in REQUIREMENTS.md, and replace the
placeholder.

First check out the kalasim repository from
https://github.com/holgerbrandl/kalasim, as described in CLAUDE.md. Do not
write kalasim code from memory. Study the examples, tell me which ones are
closest to our process, and follow their structure and style.

Then build the smallest model that answers the question. Turn each
acceptance criterion into a test, and run all tests. Finally, list your
assumptions, and the mistakes that the tests would not reveal.
```

### 3. Experiment and refine

```text
Compare simple policies for our decision. Tune them on one set of seeds, and
report the results for another one. Which obvious alternative is missing?
```
