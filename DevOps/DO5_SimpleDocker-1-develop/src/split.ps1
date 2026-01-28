param(
    [string]$Source = "container.tar",
    [int]$ChunkSizeMB = 50
)

$ChunkSize = $ChunkSizeMB * 1024 * 1024
$partNumber = 1

Write-Host "Splitting $Source into $ChunkSizeMB MB chunks..."

# Открываем файл для чтения
$inputStream = [System.IO.File]::OpenRead($Source)
$buffer = New-Object byte[] $ChunkSize

try {
    while (($bytesRead = $inputStream.Read($buffer, 0, $ChunkSize)) -gt 0) {
        $outputFileName = "{0}.part{1:000}" -f $Source, $partNumber
        $outputStream = [System.IO.File]::Create($outputFileName)
        try {
            $outputStream.Write($buffer, 0, $bytesRead)
        } finally {
            $outputStream.Close()
        }
        Write-Host "Created: $outputFileName ($([math]::Round($bytesRead/1MB, 2)) MB)"
        $partNumber++
    }
} finally {
    $inputStream.Close()
}

Write-Host "Successfully created $($partNumber - 1) parts." -ForegroundColor Green

@'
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
'@ | Out-File -FilePath "assemble.ps1" -Encoding UTF8

Write-Host "Created assemble.ps1 script for file assembly."