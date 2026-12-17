# PES 2016 (Java) — Browser Edition

[**▶ Play the game online**](https://pes2016-java.ayenaye.workers.dev/)

*PES 2016* is a Java ME (J2ME) mobile football game. This project runs it in a modern web browser and adds online multiplayer, so you can play it on a phone or PC without a Java phone.

## Features
- Plays in the browser: a WebAssembly GC build by default, with an automatic JavaScript fallback (`javascript.html`) for browsers that can't run it
- Online multiplayer: public matchmaking, or a private room with a 10-character code (works over the internet)
- Adjustable online input buffer (2 to 5 ticks) with optional network stats
- Controls, Graphics, Cheers and Downloads panels
- Download the Java ME `.jar` to play on a real phone or emulator

## How it works
A Cloudflare Worker (`relay.mjs`) serves the game from `dist/` and runs the multiplayer relay with a SQLite-backed Durable Object over WebSocket. See [`DEPLOY_ON_WINDOWS.txt`](DEPLOY_ON_WINDOWS.txt) for deployment and a two-device test, and `/api/pes/health` on the deployed site to check the relay.

## Disclaimer
This is an unofficial fan project and is not affiliated with or endorsed by Konami or the PES rights holders. Game names, content and third-party assets remain the property of their respective owners. No license to redistribute those materials is granted by this repository, and the repository is public for source availability only.
