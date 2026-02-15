#!/usr/bin/env bash
set -euo pipefail

KC_BASE_URL="${KC_BASE_URL:-http://localhost:8080}"
REALM="${KC_REALM:-realestate}"
CLIENT_ID="${KC_CLIENT_ID:-web}"
USERNAME="${KC_USERNAME:-buyer1}"
PASSWORD="${KC_PASSWORD:-buyer1}"

TOKEN_ENDPOINT="$KC_BASE_URL/realms/$REALM/protocol/openid-connect/token"

RESP="$(curl -sS -X POST "$TOKEN_ENDPOINT" \
  -H "Content-Type: application/x-www-form-urlencoded" \
  --data-urlencode "grant_type=password" \
  --data-urlencode "client_id=$CLIENT_ID" \
  --data-urlencode "username=$USERNAME" \
  --data-urlencode "password=$PASSWORD")"

echo "$RESP"
echo "$RESP" | python3 - <<'PY'
import json,sys
data=json.load(sys.stdin)
print(data.get("access_token",""))
PY
