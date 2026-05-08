# Slap Jack

Slap Jack is a 2-player Java card game built with Java Swing. Players race to slap the jack when it appears, while avoiding slapping the wrong card.

## Features

- 2-player local gameplay
- Easy, medium, and hard difficulty levels
- Automatic card flipping system
- Score tracking for both players
- Penalty system for slapping the wrong card
- First player to 5 points wins
- Main menu with instructions and quit option
- Custom card graphics and slap animations
- Background music during gameplay

## Technologies Used

- Java
- Java Swing
- Java AWT
- Java Sound API
- Eclipse IDE

## Gameplay

Cards are flipped automatically by the program. When a jack appears, players must press their assigned key as quickly as possible to slap the card and gain a point. If a player slaps a card that is not a jack, they lose a point.

The first player to reach 5 points wins the game.

## Controls

| Key | Action |
|---|---|
| Q | Player 1 slap |
| P | Player 2 slap |

## Difficulty Levels

- Easy: slower card flipping
- Medium: moderate card flipping speed
- Hard: faster card flipping

## Notes

- The original project included background music playback using a `.wav` audio file.
- The audio file was removed from the repository due to GitHub upload size limitations.

## Project Highlights

This project focused on Java GUI development, event handling, keyboard input, timers, game logic, and basic animation. Major challenges included managing player input timing, switching between game screens, displaying card images, and integrating audio playback.
