#!/bin/bash

export JAVA_HOME="$(nix build --no-link --print-out-paths nixpkgs#jdk25)"
export PATH="$JAVA_HOME/bin:$PATH"
