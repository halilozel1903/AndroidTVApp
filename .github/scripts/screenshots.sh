#!/usr/bin/env bash
# Walks through the app with the keys of a remote control and takes screenshots.
source "$(dirname "$0")/lib.sh"

keys() { for key in "$@"; do adb shell input keyevent "KEYCODE_$key"; sleep 1; done; }

adb shell pm grant "$PKG" android.permission.RECORD_AUDIO
launch
# The menu has the focus first, and the cards show their titles once the focus is on them.
wait_for "Science fiction"
keys DPAD_RIGHT DPAD_DOWN DPAD_RIGHT
wait_for "Coffee Run"
sleep 2
shot home "Coffee Run"

keys DPAD_LEFT DPAD_CENTER
wait_for "A young woman crosses"
sleep 3
shot details "Sintel"

keys DPAD_CENTER
sleep 40
keys DPAD_CENTER
sleep 2
shot playing "Blender Foundation, CC BY 3.0"
if adb logcat -d | grep -q "PlaybackException"; then
  adb logcat -d | grep -A 5 "PlaybackException" | head -30
  exit 1
fi
# The first press can close the controls instead of the player.
for _ in 1 2 3; do
  keys BACK
  sleep 2
  if ui | grep -qF "A young woman crosses"; then break; fi
done
wait_for "A young woman crosses"
keys BACK
wait_for "Coffee Run"

# Up from the first row is the search button.
keys DPAD_UP DPAD_UP DPAD_CENTER
sleep 5
keys DPAD_RIGHT
adb shell input text comedy
sleep 3
shot search "Sprite Fright"
