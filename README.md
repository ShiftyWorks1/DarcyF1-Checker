# Setup
You have to edit the strings you are looking for yourself.
In main.groovy, line #9 stands for "toCheck". The script will look for these strings within the Bingo's prizes.

# Usage
How I use this is via Task Scheduler. And this is how I set it up:

1. Create Task
2. General
   I. Name
   II. Description
   III. Run only when user is logged on - CHECK
3. Triggers
  I. New
  II. Begin the task: At log on
  III. Repeat every task: 15 minutes, for a duration of: Indefinitely
4. Actions
  I. New
  II. Action: Start a program
  III. Program/Script: C:\Windows\System32\wscript.exe
  IV. Add arguments: <PATH TO THE .VBS>
  V. Start in: <PATH TO THE PROJECT ITSELF>
5. Conditions
  I. Start only if the following network connection is available: Network
6. Settings
  I. If the running task does not end when requested, force it to stop - CHECK

Everything else is left stock.

# External libraries
[Jsoup](https://jsoup.org/]) for HTML DOM handling
