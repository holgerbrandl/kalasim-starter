# Simulation model with kalasim

This project contains a discrete-event simulation model, written in Kotlin with [kalasim](https://www.kalasim.org). Work against `REQUIREMENTS.md`.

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

## Requirements

- If `REQUIREMENTS.md` is incomplete, ask. Do not start with a model that has no purpose, objective or acceptance criteria.
- Never invent numbers silently. Add each assumption the user did not give you to the section "Assumptions".
- If a requirement changes, update `REQUIREMENTS.md`, the model and the tests together.

## Model

- Build the smallest model that answers the question. The service desk in `src/` is a placeholder. Replace it, including its tests.
- Keep all parameters in one config class, with defaults and units.
- Use durations with units (`5.minutes`), never plain numbers for time.
- Use only random numbers that belong to the simulation, so that runs are repeatable.
- Plain Kotlin only. Do not add frameworks such as Spring Boot, and ask before you add a dependency.

## Tests

- Turn each acceptance criterion into a test, with a descriptive name in backticks.
- Always test that nothing gets lost, that the same seed gives the same result, and that a simplified variant matches a known result, for example from queueing theory.
- Ask yourself which mistake would *not* be noticed by the tests, and add a check for it.
- Do not weaken or disable a test to make the build pass.

## Results

- Run `./gradlew test` after each change (`gradlew.bat` on Windows), and report failures with their output.
- Report only numbers from actual runs. Mention the seeds and the number of runs.
- Finish with your assumptions, open questions, and what could still be wrong.
- Never commit or push without approval.
