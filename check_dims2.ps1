Add-Type -AssemblyName System.Drawing
$files = @('creature.png','rock.png','crystal.png','player.png','tool.png','platform.png')
foreach ($f in $files) {
    $path = 'C:\Users\leona\Desktop\repos\crystal_cavern\assets\' + $f
    $img = [System.Drawing.Image]::FromFile($path)
    $frameW = $img.Width / 4
    Write-Host ("{0}: {1}x{2} (frame: {3}x{2})" -f $f, $img.Width, $img.Height, $frameW)
    $img.Dispose()
}