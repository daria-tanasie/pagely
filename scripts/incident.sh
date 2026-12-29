#!/usr/bin/env bash
set -euo pipefail

case "${1:-}" in
  start) extra=(-f helm/pagely/values-incident.yaml) ;;
  stop)  extra=() ;;
  *) echo "Utilizare: $0 start|stop" >&2; exit 1 ;;
esac

helm upgrade pagely helm/pagely -n pagely --reset-values "${extra[@]}" --wait --timeout 5m