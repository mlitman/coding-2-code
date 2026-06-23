sample_tree — fixture for Project 7, Problem 2 (JavaFinder)
==========================================================

This is a small, deliberately-shaped directory tree. It exists so your
recursive findJavaFiles(root) walker has something real to recurse over,
with .java files at several depths and some non-.java files mixed in so
the filtering actually has work to do.

There are exactly 7 .java files in this tree. Walked recursively and sorted
by path (the project asks you to sort), they are:

    App.java
    app/model/Member.java
    app/model/Ministry.java
    app/service/AttendanceService.java
    app/util/Dates.java
    app/util/StringHelpers.java
    test/AppTest.java

The non-.java files (this README.txt, app/config.properties,
docs/notes.txt, docs/architecture.txt) must NOT appear in your result.
They are here on purpose: a walker that returns them is over-collecting.

Note: the exact path strings your walker prints will be prefixed by
whatever root you hand it (for example sample_tree/App.java if you run
from the chapter's code directory). The order above is the sorted order
of the paths relative to the tree's root — that ordering, and the count
of 7, are what your Problem 2 test should assert against.
