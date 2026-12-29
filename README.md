# kalasim starter

Build a simulation model of your process together with an AI agent. You describe the process, and the agent builds, runs and checks the model with [kalasim](https://www.kalasim.org).

This repository is a starting point: a plain Kotlin project with a small example model, tests, an analysis with tables and charts, and rules for the agent. The article [Agentic Simulation Development](https://www.kalasim.org/articles/2026-12-29-agentic-simulation-development/) explains the approach step by step.

## What to do

- [ ] **1. Get your own copy** and check that it works
- [ ] **2. Describe your process** in the eight steps of [`REQUIREMENTS.md`](REQUIREMENTS.md). Claude can interview you.
- [ ] **3. Build the model**: Claude studies the kalasim examples, and replaces the ATM example with your model
- [ ] **4. Experiment and analyze**: compare the options for your decision, with tables, charts and an Excel file
- [ ] **5. Validate**: compare the model with your own data before you rely on it

### 1. Get your own copy

You need Git, and Java 17 or higher to start Gradle. Gradle downloads Java 25 if it is missing.

```bash
git clone https://github.com/holgerbrandl/kalasim-starter.git my-model
cd my-model
git remote remove origin

./gradlew test   # all tests should pass
./gradlew run    # simulates the ATM example, and writes tables and charts to results/
```

On Windows, use `gradlew.bat`. Then open [Claude Code](https://claude.com/claude-code) in this directory. If you do not know what to do next, ask: *What is the next step?*

### 2. Describe your process

[`REQUIREMENTS.md`](REQUIREMENTS.md) guides you through eight questions. Each one comes with an example, and you do not need to know anything about simulation or programming:

| Step | Question |
| --- | --- |
| 1. Purpose | What do you want to decide? |
| 2. Process | What happens, from start to end? Begin simple, and add detail in four levels. |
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

### 4. Experiment and analyze

First, compare the options, and get the results as tables:

```text
Compare the options for our decision variables, and report the objective for
each of them. Use the same 20 seeds for each option, and tell me how certain
the result is. Which obvious option is missing?

Export the results with Kotlin DataFrame: one row per option, one row per
run, and one row per entity. Write CSV files, and one Excel workbook with a
sheet per table.
```

Then ask for charts:

```text
Create charts with kandy that answer these questions:
- Which option meets our target, and how much do the runs differ?
- Who is worse off than the average suggests?
- Where is the bottleneck, and when does it build up?

Look at each chart before you show it to me. Tell me in one sentence what it
shows, and what surprised you.
```

Finally, question the result:

```text
Which of our estimated numbers has the largest influence on the result?
Vary each of them by 20% in both directions, show the effect in a chart, and
tell me from which value on you would recommend a different option.
```

The ATM example shows the pattern. `./gradlew run` creates these files in `results/`:

| File | Content |
| --- | --- |
| `results.xlsx` | All tables below, with one sheet each |
| `summary.csv` | One row per number of ATMs, with a confidence interval |
| `runs.csv` | One row per simulation run |
| `visits.csv` | One row per customer |
| `wait_by_option.png` | Which option meets the target? |
| `long_waits.png` | How many customers wait for a long time? |
| `queue.png` | How does the queue develop? |

### 5. Validate

```text
Here is an export of our recorded data: <file>. Use the older part to
estimate the inputs of the model. Then predict the most recent part, and
show me where the model is wrong. Plot the prediction next to the data.
```

## What is in here

| File | Purpose |
| --- | --- |
| `REQUIREMENTS.md` | Your process in eight steps. **Start here.** |
| `CLAUDE.md` | Rules for the agent |
| `src/main/kotlin/simulation/AtmQueue.kt` | The example: customers queue for an ATM |
| `src/main/kotlin/simulation/Analysis.kt` | Compares one to three ATMs, and exports tables with [Kotlin DataFrame](https://kotlin.github.io/dataframe/) |
| `src/main/kotlin/simulation/Charts.kt` | Charts with [kandy](https://kotlin.github.io/kandy/) |
| `src/main/kotlin/simulation/Main.kt` | Runs the example, and writes the results |
| `src/test/kotlin/simulation/AtmQueueTest.kt` | The checks of step 8 as tests |
| `src/test/kotlin/simulation/AnalysisTest.kt` | Checks of the tables, files and charts |
| `.github/workflows/test.yml` | Runs the tests on GitHub |

## Learn more

- [Getting started](https://www.kalasim.org/getting_started/) with kalasim, depending on your background
- [Basics](https://www.kalasim.org/basics/), [components](https://www.kalasim.org/component/) and [resources](https://www.kalasim.org/resource/) in the user guide
- [Examples](https://www.kalasim.org/examples/), including a detailed version of the [ATM queue](https://www.kalasim.org/examples/atm_queue/)
- [Agentic Simulation Development](https://www.kalasim.org/articles/2026-12-29-agentic-simulation-development/), the article about this template
- [Discussions](https://github.com/holgerbrandl/kalasim/discussions) for questions and feedback
