# Arch Package Tracker

Terminal helper for Arch Linux packages. It wraps common `pacman` commands in a
simple interactive menu and uses `yay` for AUR updates when `yay` is installed.

## Features

- Search packages with `pacman -Ss`
- Check repo updates with `pacman -Qu`
- Check AUR updates with `yay -Qua` when `yay` is available
- Show installed packages
- Find unused packages
- Clean package cache
- Install all available updates

## Requirements

- Arch Linux or an Arch-based distribution
- Java JDK 11 or newer
- `pacman`
- `yay` is optional, only needed for AUR update checks

Check Java:

```bash
java -version
javac -version
```

## Quick Start

Clone the project and run it:

```bash
git clone <https://github.com/symphony52/ArchChan>
cd ArchPackageTracker
./run.sh
```

## Install Commands

To install user commands into `~/.local/bin`:

```bash
./install.sh
```

After that, start the app from any terminal:

```bash
арч трекер
```

English command is also available:

```bash
archtracker
```

If the command is not found, make sure `~/.local/bin` is in your `PATH`:

```bash
export PATH="$HOME/.local/bin:$PATH"
```

Add that line to your shell config if needed, for example `~/.bashrc`.

## Manual Run

```bash
javac -d bin $(find src -name '*.java')
java -cp bin App
```

## Menu

When the app starts, choose a number from the menu:

```text
1  Search for a package
2  Check for updates
3  Show installed packages
4  Find unused packages
5  Clean cache
6  Show package info
7  Install all updates
0  Exit
```

## Notes

Some commands are interactive and may ask for confirmation or sudo password.
The app prints a clear warning when `yay` is missing and continues with `pacman`
where possible.
