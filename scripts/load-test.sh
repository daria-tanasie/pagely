#!/usr/bin/env bash
set -euo pipefail

kubectl -n pagely run load-test --rm -i --restart=Never \
  --image=curlimages/curl --command -- sh -c '
    end=$(($(date +%s) + 180))
    for i in $(seq 30); do
      while [ $(date +%s) -lt $end ]; do
        curl -s -o /dev/null http://pagely-books:8080/api/books
      done &
    done
    wait
    echo gata'