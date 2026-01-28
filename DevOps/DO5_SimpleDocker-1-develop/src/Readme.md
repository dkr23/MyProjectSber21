
## Восстановление файла container.tar

Файл container.tar был разделён на части из-за ограничения GitHub (100MB на файл).

## Как собрать обратно:

### Способ 1: PowerShell
\`\`\`powershell
.\assemble.ps1
\`\`\`

### Способ 2: Вручную
\`\`\`powershell
cat container.tar.part* > container.tar.restored
## или в PowerShell:
Get-Content container.tar.part* -Encoding Byte | Set-Content container.tar.restored -Encoding Byte
\`\`\`

Части:
- container.tar.part001 (30 MB)
- container.tar.part002 (30 MB)
- container.tar.part003 (30 MB)
- container.tar.part004 (30 MB)
- container.tar.part005 (30 MB)
- container.tar.part006 (30 MB)
- container.tar.part007 (20.75 MB)


#### | Out-File -FilePath "README-SPLIT.txt" -Encoding UTF8