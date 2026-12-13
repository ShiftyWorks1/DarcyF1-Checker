' This .vbs is needed to avoid the PowerShell window showing up when the task runs

' Test the current directory
'WScript.Echo "Current directory: " & shell.CurrentDirectory

Set shell = CreateObject("WScript.Shell")
shell.CurrentDirectory = Left(WScript.ScriptFullName, InStrRev(WScript.ScriptFullName, "\") - 1)
shell.Run """C:\Program Files (x86)\Groovy\bin\groovy.bat"" ""D:\Projects\darcyf1_checker\main.groovy""", 0, False
