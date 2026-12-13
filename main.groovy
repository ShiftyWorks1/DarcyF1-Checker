import java.util.Base64
import java.nio.charset.StandardCharsets

@Grab('org.jsoup:jsoup:1.23.2')
import org.jsoup.Jsoup

url = 'https://www.darcyf1.com/bingo.php'
// Have to keep the words lowercase
toCheck = ['booster', 'coupon', 'inverse', '112.', 'piece', '95.', '40.', '82.', '71']

response = Jsoup.connect(url).timeout(5000).ignoreHttpErrors(false).execute()

if (response.statusCode() != 200) {
    println "ERROR: Site returned code ${response.statusCode()}"
    return 1
}

prizeText = response.parse().select('.prize').text().toLowerCase()

matches = []
toCheck.each { word ->
    def count = prizeText.count(word)
    if (count > 0) {
        //println "'${word}' found ${count} time(s)"
        matches << "${word.capitalize()} was found ${count} time(s)"
    }
}

// If any of the words were found, show a Windows toast notification
if (matches) {
    script = '''
    $ErrorActionPreference = 'Stop'
    Add-Type -AssemblyName System.Windows.Forms
    Add-Type -AssemblyName System.Drawing
    $notification = New-Object System.Windows.Forms.NotifyIcon
    try {
        $notification.Icon = [System.Drawing.SystemIcons]::Information
        $notification.BalloonTipTitle = $env:TOAST_TITLE
        $notification.BalloonTipText = $env:TOAST_MESSAGE
        $notification.Visible = $true
        $notification.ShowBalloonTip(5000)
        Start-Sleep -Seconds 6
    } finally {
        $notification.Dispose()
    }
    '''

    encodedScript = Base64.getEncoder().encodeToString(script.getBytes(StandardCharsets.UTF_16LE))
    processBuilder = new ProcessBuilder(
        'powershell.exe', '-NoProfile', '-NonInteractive',
        '-EncodedCommand', encodedScript
    ).redirectErrorStream(true)
    processBuilder.environment().put('TOAST_TITLE', 'DarcyF1 Notification')
    processBuilder.environment().put('TOAST_MESSAGE', matches.join(', '))
    process = processBuilder.start()
    output = process.inputStream.getText('UTF-8')
    exitCode = process.waitFor()

    if (exitCode != 0) {
        throw new IOException("ERROR: Windows toast notification failed (exit ${exitCode}): ${output.trim()}")
    }
}

return
