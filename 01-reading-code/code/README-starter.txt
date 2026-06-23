StudyGroupTracker — starter pack README
=======================================

What this program is supposed to do (highest level only — this is NOT a spec;
specifications are Chapter 2's topic):

StudyGroupTracker is a small console tool for a campus ministry's study-group
coordinator. The coordinator creates a handful of named study groups (for
example "Romans" or "Galatians"), then records attendance one line at a time:
each record names a group and the member who showed up to one session. New
members are registered automatically the first time they are seen. At the end
the tool prints a one-line summary per group — the group's name, how many
distinct members it has, and how many sessions have been held — and it can
report, per member, both the raw number of sessions attended and that member's
attendance rate as a percentage of all sessions the group has held.

Intended behavior worth knowing as you read:

- A group's "session count" is meant to reflect how many study sessions the
  group has actually held.
- A member's "attendance rate" is meant to be a whole-number percentage from
  0 to 100 of the sessions that member attended.
- The tracker is capped at a small number of groups; attempts to add beyond
  the cap are supposed to be refused.

Your job (Project 1) is to READ this program and write a comprehension brief:
what it does, what each class is for, how data flows through main, three
reviewer questions, and two real bugs or fragilities. Do not "fix" anything at
the Normal or Medium tier. At the Hard tier you may refactor WITHOUT changing
behavior, verified by StudyGroupTrackerTest.

Files in this pack:
- StudyGroupTracker.java       the ~200-line program you are reading (the target)
- StudyGroupTrackerTest.java   a small test suite the program passes today
- README-starter.txt           this file
