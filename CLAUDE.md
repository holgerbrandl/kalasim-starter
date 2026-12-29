# Simulation model with kalasim

This project contains a discrete-event simulation model, written in Kotlin with [kalasim](https://www.kalasim.org). Work against `REQUIREMENTS.md`.

## Find out what to do next

Check the state of the project at the start of a session, and tell the user what the next step is:

| State | Next step |
| --- | --- |
| Steps in `REQUIREMENTS.md` are still marked with `TODO` | Interview the user as described below. Do not write code yet. |
| The requirements are complete, but `src/` still contains the ATM example | Study kalasim as described below, then build the model |
| The model is built, and its tests pass | Compare and analyze the options for the decision, as described in "Analysis" |
| The options are compared | Validate the model with recorded data |

`README.md` contains a prompt for each step. The approach is described in [Agentic Simulation Development](https://www.kalasim.org/articles/2026-12-29-agentic-simulation-development/).

## Interview: complete REQUIREMENTS.md

The user knows the process, but not necessarily simulation or programming.

- Go through the eight steps in their order, and ask one question at a time, in plain language. Refer to the user's process, and not to kalasim terms.
- Write each answer into the file, and remove the example of that step. Ask back if an answer is vague, or contradicts an earlier one.
- In step 2, begin with the normal case, and then go up the levels described there. For each step, ask who or what does something, with what, how long it takes, and what happens next. Stop at the lowest level that answers the question of step 1, and note what you leave out.
- Ask in particular for what people tend to forget: exceptions, variation, priorities, breaks, and where the process ends.
- If the user does not know a number, do not invent one. Add it to "Open questions", and suggest how to find out.
- At the end, summarize the process in five sentences, and ask whether it is right.

## Before you write any model code: study kalasim

**This step is mandatory.** Do not write kalasim code from memory. The API has changed between versions, and code that looks right may use functions that do not exist.

1. Check out the kalasim sources, in the version used in `build.gradle.kts`, if `reference/kalasim` does not exist yet:

   ```bash
   git clone --depth 1 --branch v1.3.6 https://github.com/holgerbrandl/kalasim.git reference/kalasim
   ```

2. Read the examples that are closest to the process in `REQUIREMENTS.md`:

   | In `reference/kalasim/` | Content |
   | --- | --- |
   | `src/test/kotlin/org/kalasim/examples/` | Complete models: bank, hospital, machine shop, car wash, traffic |
   | `src/test/kotlin/org/kalasim/examples/api/` | One small example per feature |
   | `src/test/kotlin/org/kalasim/test/` | Exact behavior of requests, priorities, interruptions and queues |
   | `docs/userguide/docs/` | User guide, start with `basics.md`, `component.md` and `resource.md` |

   Models that look ahead before they decide (`explore`) are experimental, and not part of this release. Their [examples](https://github.com/holgerbrandl/kalasim/tree/master/modules/explore/src/test/kotlin/org/kalasim/explore/examples) are on the `master` branch. Ask the user before you use them.

3. Tell the user which examples you will follow, and what you will reuse from them, before you build the model.

If you are unsure about a function, search for it in `reference/kalasim`. That directory is for reading only. It is ignored by Git, and must not be changed or added to the build. Its own `CLAUDE.md` is about the development of kalasim, and does not apply here.

## From requirements to the model

Each step of `REQUIREMENTS.md` has its place in the code. The ATM example shows all of them:

| Step | In the model | In the ATM example |
| --- | --- | --- |
| 1. Purpose | What `Main.kt` answers | How many ATMs do we need? |
| 2. Process | `process()` of a `Component`, with `request`, `hold` and `wait` | `Customer.process()` |
| 3. Entities | Classes that extend `Component`, created by a `ComponentGenerator` | `Customer` |
| 4. Resources | `Resource`, or `State` for conditions | `atm` |
| 5. Decision variables | Parameters in the config class, compared in `Main.kt` | `AtmConfig.atms` |
| 6. Numbers | Defaults in the config class, and distributions | `timeBetweenCustomers`, `meanServiceTime` |
| 7. Objective | Built-in metrics of kalasim, compared with the target | `meanWait`, and the tables and charts in `Analysis.kt` and `Charts.kt` |
| 8. Checks | Tests | `AtmQueueTest` |

- Add each assumption the user did not give you to the section "Assumptions".
- If a requirement changes, update `REQUIREMENTS.md`, the model and the tests together.

## Model

- Build the smallest model that answers the question. If the process has a level of 2 or higher, start with level 1, test it, and add one level at a time. Keep the tests of the previous levels.
- The ATM queue in `src/` is an example. Follow its structure, and replace it, including its tests.
- Keep all decision variables and numbers in one config class, with defaults and units.
- Describe the process of each actor as a `Component`.
- Prefer the built-in metrics of kalasim, such as `resource.requesters.lengthOfStayStatistics`, to counters of your own.
- Use durations with units (`5.minutes`), never plain numbers for time.
- Use only random numbers that belong to the simulation, so that runs are repeatable.
- Plain Kotlin only. Do not add frameworks such as Spring Boot, and ask before you add a dependency.

## Tests

- Turn each check of step 8 into a test, with a descriptive name in backticks.
- Always test that nothing gets lost, that the same seed gives the same result, and that a simplified variant matches a known result, for example from queueing theory.
- Ask yourself which mistake would *not* be noticed by the tests, and add a check for it.
- Do not weaken or disable a test to make the build pass.

## Analysis

`Analysis.kt` and `Charts.kt` show the pattern: run each option with the same seeds, turn the records of kalasim into tables, then export and plot them. Replace them together with the model.

Experiment:

- Compare options with the same seeds, and use at least 20 runs. Report a 95% confidence interval, with Student's t for a small number of runs. If it is not clear which option is better, say so, or simulate more.
- Look at more than the mean: high percentiles or the share of bad cases, utilization, and how queues develop over time. Explain *why* an option is better, and name the bottleneck.
- Check how much the result depends on the numbers marked as estimated or unknown in step 6. Vary them, and say from which value on the decision would change.
- Say so if the model starts empty but the process does not, and if entities that are not finished yet are missing in a table.

Tables, with [Kotlin DataFrame](https://kotlin.github.io/dataframe/):

- Describe each row with a small data class, and convert a list of them with `toDataFrame()`. Use one row per run, and one row per entity.
- Take the data from what kalasim records: `resource.activities` for each completed use of a resource, `requesters.sizeTimeline` for queues, `claimedTimeline` for utilization. Avoid `occupancyTimeline` and `resource.timeline` for long runs, since they get very slow with many events.
- Export to `results/`, as CSV for other tools and as one Excel workbook with a sheet per table. Say which units the columns have.
- Always read CSV files with an explicit locale, such as `ParserOptions(locale = Locale.ENGLISH)`, and check a few values. Otherwise, a computer with German settings reads `7.09` as `7.09E15`, without an error.

Charts, with [kandy](https://kotlin.github.io/kandy/):

- One chart answers one question. Use the question as the title, name the axes with units, and show the target.
- Show each run as a point instead of only the average, so that the user can see how much runs differ.
- Use one color for one series, light to dark for ordered options, and never two y axes.
- Look at each image after you have created it, and fix what is hard to read. Tell the user in one sentence what it shows.

An error in the analysis is as bad as an error in the model. Test that the tables agree with the metrics of the model, as in `AnalysisTest`.

## Results

- Run `./gradlew test` after each change (`gradlew.bat` on Windows), and report failures with their output.
- Report only numbers from actual runs. Mention the seeds and the number of runs.
- Start with the answer to the question of step 1, then the evidence, and refer to the files in `results/`.
- Finish with your assumptions, open questions, and what could still be wrong.
- Never commit or push without approval.
