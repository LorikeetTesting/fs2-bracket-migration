# FS2 Bracket Migration Comparison

This repository contains a small example of a migration done both using a regular custom Scalafix rule and using Lorikeet.

Note that we have seperate builds for both rules because the project is Scala 2.12 (as this is the version needed for the relevant version of FS2 for this migration), the local rule is compiled with Scala 2.12 as well, but Lorikeet is Scala 3 (cross compiled to Scala 2.13).

To run the migration using the local Scalafix rule:

```
sbt "bracketScalafix2_12 / scalafix BracketMigration"
```

To run the migration using the Lorikeet rule (Lorikeet must me available, e.g. published locally):

```
sbt "bracketLorikeet2_12 / scalafix MetaRule"
```
