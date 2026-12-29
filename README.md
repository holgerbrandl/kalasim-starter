# kalasim starter

Build a simulation model of your process together with an AI agent. You describe the process, and the agent builds, runs and checks the model with [kalasim](https://www.kalasim.org).

This repository is a starting point: a plain Kotlin project with a small example model, tests, and rules for the agent. The article [Agentic Simulation Development](https://www.kalasim.org/articles/2026-12-29-agentic-simulation-development/) explains the approach step by step.

## What to do

- [ ] **1. Get your own copy** and check that it works
- [ ] **2. Describe your process** in the eight steps of [`REQUIREMENTS.md`](REQUIREMENTS.md). Claude can interview you.
- [ ] **3. Build the model**: Claude studies the kalasim examples, and replaces the ATM example with your model
- [ ] **4. Experiment**: compare options for your decision
- [ ] **5. Validate**: compare the model with your own data before you rely on it

### 1. Get your own copy

You need Git, and Java 17 or higher to start Gradle. Gradle downloads Java 25 if it is missing.

```bash
git clone https://github.com/holgerbrandl/kalasim-starter.git my-model
cd my-model
git remote remove origin

./gradlew test   # all tests should pass
./gradlew run    # simulates the ATM example
```

On Windows, use `gradlew.bat`. Then open [Claude Code](https://claude.com/claude-code) in this directory. If you do not know what to do next, ask: *What is the next step?*

### 2. Describe your process

[`REQUIREMENTS.md`](REQUIREMENTS.md) guides you through eight questions. Each one comes with an example, and you do not need to know anything about simulation or programming:

| Step | Question |
| --- | --- |
| 1. Purpose | What do you want to decide? |
| 2. Process | What happens, from start to end? |
| 3. Entities | Who or what moves through the process? |
| 4. Resources | What do they have to wait for? |
| 5. Decision variables | What can you change? |
| 6. Numbers | How much, how long, how often? |
| 7. Objective | What is a good result? |
| 8. Checks | How will you notice that the model is wrong? |

Fill it in yourself, or let Claude interview you:

```text
Go through REQUIREMENTS.md with me, one step at a time. Ask one question at
a time, in plain language, and write down my answers.

Do not invent numbers. Add everything I cannot answer to "Open questions".
Do not write any code yet.
```

Read the result before you continue. A mistake is cheapest to fix here.

### 3. Build the model

```text
Build the simulation model described in REQUIREMENTS.md, and replace the
ATM example.

First check out the kalasim repository from
https://github.com/holgerbrandl/kalasim, as described in CLAUDE.md. Do not
write kalasim code from memory. Study the examples, tell me which ones are
closest to our process, and follow their structure and style.

Then build the smallest model that answers the question. Turn each check of
step 8 into a test, and run all tests. Finally, list your assumptions, and
the mistakes that the tests would not reveal.
```

### 4. Experiment

```text
Compare the options for our decision variables, and report the objective for
each of them. Use several seeds, and tell me how certain the result is.
Which obvious option is missing?
```

### 5. Validate

```text
Here is an export of our recorded data: <file>. Use the older part to
estimate the inputs of the model. Then predict the most recent part, and
show me where the model is wrong.
```

## What is in here

| File | Purpose |
| --- | --- |
| `REQUIREMENTS.md` | Your process in eight steps. **Start here.** |
| `CLAUDE.md` | Rules for the agent |
| `src/main/kotlin/simulation/AtmQueue.kt` | The example: customers queue for an ATM |
| `src/main/kotlin/simulation/Main.kt` | Runs the example, and compares one to three ATMs |
| `src/test/kotlin/simulation/AtmQueueTest.kt` | The checks of step 8 as tests |
| `.github/workflows/test.yml` | Runs the tests on GitHub |

## Learn more

- [Getting started](https://www.kalasim.org/getting_started/) with kalasim, depending on your background
- [Basics](https://www.kalasim.org/basics/), [components](https://www.kalasim.org/component/) and [resources](https://www.kalasim.org/resource/) in the user guide
- [Examples](https://www.kalasim.org/examples/), including a detailed version of the [ATM queue](https://www.kalasim.org/examples/atm_queue/)
- [Agentic Simulation Development](https://www.kalasim.org/articles/2026-12-29-agentic-simulation-development/), the article about this template
- [Discussions](https://github.com/holgerbrandl/kalasim/discussions) for questions and feedback
