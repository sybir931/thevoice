# The Voice (Fabric, Minecraft 1.21.11)

## Build the jar
On your PC: install JDK 21 and Gradle 9.6.0, then run `gradle build` in this folder.
The jar is in `build/libs/` (use the one without "sources").
Or upload this folder to a GitHub repository (include the hidden `.github` folder),
open Actions, and download `thevoice-jar` when the run finishes.

## Install
1. Install Fabric Loader for 1.21.11.
2. Put in `mods`: this jar, Fabric API, and Simple Voice Chat (Fabric 1.21.11).
3. Download `vosk-model-small-en-us-0.15` from https://alphacephei.com/vosk/models
   Unzip it and rename the folder to `model`, so you have `config/thevoice/model/am/...`
4. In multiplayer, only the server needs this jar and the model. Everyone who talks needs Simple Voice Chat.

## Get the item
    /give @s minecraft:closed_eyeblossom[minecraft:enchantments={"thevoice:the_voice":1}]

## Use it
Hold it, talk, and say one of these (English). Range is 16 blocks.
- stop / freeze: they can't walk
- come / follow: they come to you
- leave / run: they move away
- jump, fly, drop, sleep, look
- attack: hostile-capable mobs attack others, never you
- burn: sets them on fire for a few seconds
- faster / slower: changes their speed for 10 seconds
- free: cancels your orders

You are never affected by your own voice. Lasting orders end after 8 seconds.
In singleplayer, use "Open to LAN" if voice chat does not connect.
