Set WshShell = CreateObject("WScript.Shell")
WshShell.Run chr(34) & "C:\Users\HP\eclipse-workspace\SendEmail\sendmail.bat" & chr(34), 0
Set WshShell = Nothing
