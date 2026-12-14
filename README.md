# UQuest - Separated Java + MySQL Project

## Project structure
- `Main.java`: console menu and user input
- `config/DBConnection.java`: MySQL connection
- `model`: Student, Quest and Reward classes
- `dao`: database access classes (JDBC)
- `service`: quest completion and reward redemption logic
- `sql/uquest_schema.sql`: database and table creation plus starter quest/reward rows

## Setup
1. Install JDK 17 or later and MySQL Server.
2. Open `sql/uquest_schema.sql` in MySQL Workbench and execute it.
3. In `src/config/DBConnection.java`, set your own MySQL password. Do not share it.
4. Download MySQL Connector/J from https://dev.mysql.com/downloads/connector/j/ and copy its `.jar` file into `lib`.
5. Double-click `run.bat`, or run ` .\run.bat ` in the VS Code terminal.

## Important: database-driven values
Quests and rewards are no longer hardcoded in Java. `QuestDAO` and `RewardDAO` read them from MySQL each time the menu is opened. When a quest/reward is selected, the service fetches its current XP value from MySQL again. Student profiles and leaderboard are also read from MySQL.

For example, run these SQL statements in MySQL Workbench, then choose View Quests / View Rewards in the Java program:

```sql
USE uquest;
UPDATE quests SET xp = 800 WHERE quest_id = 1;
UPDATE rewards SET xp_cost = 1200 WHERE reward_id = 1;
```

The next database read will show the new values. The Java source code itself does not rewrite; the data used by Java comes from the database.

## Existing database note
If you already have the old `uquest` database, back it up first. The new schema adds `quests` and `rewards` tables and creates foreign keys for the completion/redemption tables. If the old completion/redemption tables already exist, MySQL's `CREATE TABLE IF NOT EXISTS` will not add missing foreign keys to those old tables. The basic program can still use them, but use a fresh database or carefully migrate the old tables if you need those constraints.

## Features retained
- Register, view and update student profiles using roll number
- View quests and complete each quest only once
- Earn XP and redeem rewards
- View leaderboard and completed quest progress
- Student data and progress remain stored in MySQL after exit
