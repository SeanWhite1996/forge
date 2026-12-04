
# Commander's Nexus

## Project Version
Development: V0.0.1
Project Documentation: V1.0
Status: Foundation Setup

## Project Vision

Commander's Nexus is a standalone, Commander-focused Magic: The Gathering simulator built upon the open-source Forge project.

The objective is to retain Forge's extensive rules engine, card database and artificial intelligence while creating a modern, responsive and visually satisfying gameplay experience.

The project takes inspiration from Forge's functional interface, enhanced with smooth card animations, sound effects and improved usability.

## Core Development Principles

- Rules accuracy is the highest priority.
- Preserve existing Forge card implementations.
- Avoid rewriting established game logic unnecessarily.
- No mandatory subscriptions.
- No paid hosting requirements.
- No card ownership or booster pack restrictions.
- No external game engine required.
- Develop incrementally, one step at a time.
- Test changes before progressing.
- Preserve project documentation and development history.
- Comply with upstream software licensing and applicable artwork usage requirements.

## Target Platform

- Windows desktop PC.
- Local installation.
- Local AI opponents.
- Internet access for card images and database updates.
- Offline gameplay where supported by locally available resources.

## Game Format

Commander is the only intended gameplay format.

Requirements:

- Two to four players.
- Human versus AI gameplay.
- Standard Commander deck construction rules.
- Colour identity validation.
- Singleton restrictions and permitted exceptions.
- Commander legality and banned list validation.
- Commander damage tracking.
- Commander tax.
- Partner and other supported commander combinations.
- Multiplayer priority and combat.
- Commander bracket selection.

Existing non-Commander engine functionality should not be removed if doing so risks breaking shared game logic.

## Rules Engine

Use the existing Forge rules engine.

Preserve support for:

- Mana generation and payment.
- Turn phases and steps.
- Priority and the stack.
- Combat and damage.
- Triggered and activated abilities.
- Replacement and prevention effects.
- Continuous effects and layers.
- State-based actions.
- Tokens and counters.
- Transforming and double-faced cards.
- Alternative casting costs.
- Graveyard and exile interactions.
- Commander-specific mechanics.

All player and AI actions must be validated by the rules engine.

Complete rules accuracy is a development objective, not an assumed guarantee. Unsupported cards and incorrect interactions must be documented and tested.

## Card Library

- Authentic Magic: The Gathering cards.
- Original card artwork and frames.
- Selectable card printings.
- Support for alternate artwork.
- Support for double-faced cards.
- Searchable card database.
- Deck importing from compatible text lists.
- Moxfield-compatible deck imports.
- Local image caching where permitted.

## Visual Direction

The interface should resemble a modernised version of Forge rather than a recreation of MTG Arena.

Design priorities:

- Clean and readable battlefield.
- Full-size card inspection.
- Large, clearly visible cards.
- Dedicated player battlefields.
- Visible command zones.
- Visible libraries, graveyards and exile zones.
- Clear stack presentation.
- Detailed gameplay log.
- Highlight legal actions.
- Responsive controls.
- Minimal unnecessary visual clutter.
- Optional fantasy battlefield backgrounds.

## Card Animations

Implement smooth animations for:

- Drawing cards.
- Playing lands.
- Casting spells.
- Moving cards onto the stack.
- Resolving spells.
- Tapping and untapping.
- Attacking and blocking.
- Dealing combat damage.
- Destroying permanents.
- Sacrificing permanents.
- Exiling cards.
- Returning cards to hand.
- Reanimation.
- Creating tokens.
- Adding and removing counters.
- Transforming double-faced cards.
- Shuffling libraries.
- Commander zone transitions.

Animations must never alter the underlying game state or rules.

Provide adjustable animation speeds and an option to disable animations.

## Audio

Implement sound effects for:

- Card drawing.
- Card placement.
- Tapping and untapping.
- Mana generation.
- Spell casting.
- Combat.
- Damage.
- Destruction.
- Reanimation.
- Transformation.
- Turn transitions.
- Victory and defeat.

Provide independent volume controls for:

- Master volume.
- Sound effects.
- Music.
- Ambient audio.

All audio assets must have appropriate usage rights.

## Artificial Intelligence

Preserve Forge's existing AI initially.

Future improvements:

- Commander-specific threat assessment.
- Better multiplayer decision-making.
- Improved resource management.
- Better removal timing.
- Improved deck synergy recognition.
- Improved combat decisions.
- Configurable difficulty levels.
- Optional AI personalities.

AI must not bypass rules enforcement or gain unfair access to hidden information.

## Deck Management

- Create and edit Commander decks.
- Import existing decks.
- Validate deck legality.
- Select preferred card printings.
- Save multiple decks.
- Select AI opponent decks.
- Configure multiplayer matches.
- Support Commander bracket filtering where practical.

## Initial Test Decks

Primary player commander:

Joshua, Phoenix's Dominant

Initial AI opponents:

- Henzie "Toolbox" Torre
- Muldrotha, the Gravetide
- Isshin, Two Heavens as One

The Joshua deck should preserve Final Fantasy card printings.

Use these decks to test gameplay, triggered abilities, graveyard interactions, transformations and multiplayer functionality.

## Development Roadmap

### Phase 1 - Foundation

- [x] Create Forge fork.
- [x] Create development branch.
- [ ] Establish project documentation.
- [ ] Configure local development environment.
- [ ] Clone development repository.
- [ ] Compile unmodified Forge baseline.
- [ ] Verify baseline Commander gameplay.

### Phase 2 - Commander Focus

- [ ] Review existing desktop interface.
- [ ] Create Commander-focused main menu.
- [ ] Improve match configuration.
- [ ] Review deck importing.
- [ ] Improve battlefield layout.
- [ ] Improve card inspection.

### Phase 3 - Animations

- [ ] Establish animation architecture.
- [ ] Implement card draw animation.
- [ ] Implement card placement animation.
- [ ] Implement tapping and untapping.
- [ ] Implement spell animations.
- [ ] Implement combat animations.
- [ ] Implement zone transition animations.
- [ ] Implement animation settings.

### Phase 4 - Audio

- [ ] Establish audio architecture.
- [ ] Implement card sound effects.
- [ ] Implement spell sound effects.
- [ ] Implement combat sound effects.
- [ ] Implement music and ambient audio.
- [ ] Implement volume settings.

### Phase 5 - AI Improvements

- [ ] Evaluate existing Commander AI.
- [ ] Improve threat assessment.
- [ ] Improve multiplayer decisions.
- [ ] Evaluate difficulty settings.
- [ ] Test deck-specific strategies.

### Phase 6 - Quality Assurance

- [ ] Commander rules regression testing.
- [ ] Card interaction testing.
- [ ] Multiplayer testing.
- [ ] Performance optimisation.
- [ ] Accessibility testing.
- [ ] Stability testing.
- [ ] Build standalone Windows distribution.

## Repository Structure

Upstream:
Card-Forge/forge

Branches:

- master: Original Forge baseline.
- commanders-nexus-dev: Active project development.

Primary areas to investigate:

- forge-game
- forge-ai
- forge-core
- forge-gui
- forge-gui-desktop

Actual implementation locations must be verified before modifying source code.

## Development Workflow

1. Identify one development objective.
2. Inspect relevant existing code.
3. Preserve existing functionality.
4. Implement the smallest practical change.
5. Compile and test.
6. Document results and known issues.
7. Commit verified changes.
8. Update the development roadmap.

Do not mark untested features as verified.

## Current Development State

Forge fork created successfully.
Development branch created successfully.
No game source code modified.
Local development environment not yet configured.
Baseline compilation and gameplay not yet verified.

Earlier browser interface prototypes have been retired.

## Next Development Step

Configure the local development environment and compile Forge successfully before implementing new gameplay presentation features.

## Project Change Log

### V0.0.1

- Established project vision.
- Selected Forge as the underlying foundation.
- Created GitHub fork.
- Created isolated development branch.
- Selected modernised Forge-style interface.
- Established Commander-only project scope.
- Established animation and audio requirements.
