# Requirements

Describe your process in eight steps. No programming or simulation knowledge is needed, and rough answers are fine to begin with.

Each step shows the answer for the example in this repository, an ATM. Replace `TODO` with your own answer, or let Claude interview you:

```text
Go through REQUIREMENTS.md with me, one step at a time.
```

## 1. Purpose: what do you want to decide?

Name one decision, who makes it, and how often. A model that has to answer everything answers nothing.

> **Example:** The branch manager has to decide once a year how many ATMs to install.

**Your answer:** TODO

## 2. Process: what happens, from start to end?

List the steps in the order in which they happen. Say where the process starts and ends, and what you leave out on purpose.

For each step, answer four questions: **who or what** does something, **with what**, **how long** does it take, and **what happens next**? If the next step is not always the same, say what it depends on, and how often each case happens.

Begin with level 1, and add the next level only if your decision depends on it:

| Level | Describe | Say, for example |
| --- | --- | --- |
| 1. One queue | The normal case, from start to end | "A customer waits for a free ATM, uses it, and leaves." |
| 2. Variants | Different kinds, priorities and routes | "20% of the orders are urgent, and go first." |
| 3. Several stages | Stages that depend on each other, shifts, breakdowns, rework | "If the shelf in front of packing is full, picking has to stop." |
| 4. Rules | Decisions made while the process is running, and what is known at that time | "If more than 20 orders wait at noon, the team leader calls a second packer." |

The [article](https://www.kalasim.org/articles/2026-12-29-agentic-simulation-development/#describe-a-process) describes the same workshop on all four levels.

> **Example:**
> 1. A customer arrives at the branch.
> 2. The customer waits until an ATM is free, first come, first served.
> 3. The customer withdraws money, and leaves.
>
> Left out: customers who give up waiting, and ATMs that run out of cash. This is level 1.

**Your answer:** TODO

## 3. Entities: who or what moves through the process?

Orders, patients, parcels, trucks, machines that need repair. Mention the differences that matter, such as urgent and normal orders.

> **Example:** Customers. All of them are treated the same.

**Your answer:** TODO

## 4. Resources: what do they have to wait for?

People, machines, rooms, vehicles, storage space. How many are there, when are they available, and who comes first if several are waiting?

> **Example:** One ATM, available all day. First come, first served.

**Your answer:** TODO

## 5. Decision variables: what can you change?

These are the levers you control, with the options worth comparing. Everything else is given.

> **Example:** The number of ATMs: 1, 2 or 3.

| Decision variable | Today | Options |
| --- | --- | --- |
| TODO | | |

## 6. Numbers: how much, how long, how often?

Give typical values, and how much they vary. Say where a number comes from: measured, estimated, or unknown.

> **Example:** On average, a customer arrives every 10 minutes, at random (measured). A withdrawal takes 6 minutes on average, sometimes much longer (estimated).

| Number | Typical value | Variation | Source |
| --- | --- | --- | --- |
| TODO | | | |

## 7. Objective: what is a good result?

Name one to three measures, and the target or the cost of each. If they conflict, say which one matters more. Then say what you need to see to be convinced: which comparison, which table, which chart? Who gets the result, and in which format?

> **Example:** Customers wait for less than 5 minutes on average, with as few ATMs as possible.
>
> To be convinced, the branch manager wants to see:
> - the mean wait for each number of ATMs, compared with the target
> - how many customers wait for a long time, because an average hides them
> - how the queue develops over time
>
> The results are needed as an Excel file.

**Your answer:** TODO

## 8. Checks: how will you notice that the model is wrong?

What do you already know about the process that the model has to reproduce? Each check becomes an automated test.

> **Example:**
> - No customer gets lost: everyone is waiting, being served, or done.
> - With one ATM, customers wait for 9 minutes on average, as known from queueing theory.
> - A second ATM reduces the wait.

**Your answer:** TODO

---

# Filled in by Claude, confirmed by you

## Assumptions

Everything the model needs, but you did not say.

| Assumption | Value | Confirmed |
| --- | --- | --- |

## Open questions

What is not known yet, and who could answer it?
