# Security policy

## Reporting a problem

Please do not open a public issue. Use the private report on this repository (Security, Report a vulnerability), or contact the owner through his GitHub profile. You will get an answer within a week.

## What must never be committed

- `.env` files, API keys, tokens and passwords
- Signing keys, certificates and keystores
- Local assistant tool files (`.claude/`, `CLAUDE.md`, `.mcp.json`)
- Personal data, including real documents or contact lists used for testing

The `.gitignore` keeps these out. If one is committed by mistake, treat it as leaked: rotate it first, then remove it from the history.
