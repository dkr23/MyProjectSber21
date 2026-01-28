# Скрипт для сборки файла
$parts = Get-ChildItem "container.tar.part*" | Sort-Object Name
$output = [System.IO.File]::Create("container.tar.restored")
foreach ($part in $parts) {
    Write-Host "Adding: $($part.Name)"
    $bytes = [System.IO.File]::ReadAllBytes($part.FullName)
    $output.Write($bytes, 0, $bytes.Length)
}
$output.Close()
Write-Host "File restored as: container.tar.restored" -ForegroundColor Green
