#!/usr/bin/env bash
# Walks through the app with the keys of a remote control and takes screenshots.
source "$(dirname "$0")/lib.sh"

keys() { for key in "$@"; do adb shell input keyevent "KEYCODE_$key"; sleep 1; done; }

adb shell pm grant "$PKG" android.permission.RECORD_AUDIO
launch
wait_for "Sintel"
keys DPAD_RIGHT DPAD_DOWN DPAD_RIGHT
sleep 2
shot home "Coffee Run"

keys DPAD_LEFT DPAD_CENTER
wait_for "More movies"
sleep 3
shot details "Watch"

keys DPAD_CENTER
sleep 40
keys DPAD_CENTER
sleep 2
shot playing "Blender Foundation, CC BY 3.0"
if adb logcat -d | grep -q "PlaybackException"; then
  adb logcat -d | grep -A 5 "PlaybackException" | head -30
  exit 1
fi
keys BACK BACK
wait_for "Sintel"

# Up from the first row is the search button.
keys DPAD_UP DPAD_UP DPAD_CENTER
sleep 5
keys DPAD_RIGHT
adb shell input text comedy
sleep 3
shot search "Sprite Fright"
