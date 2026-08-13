#!/usr/bin/env bash
set -euo pipefail

project_dir="$(cd "$(dirname "$0")" && pwd)"
bin_dir="${HOME}/.local/bin"

mkdir -p "$bin_dir"

cat > "${bin_dir}/archtracker" <<EOF
#!/usr/bin/env bash
set -euo pipefail

exec "${project_dir}/run.sh" "\$@"
EOF

cat > "${bin_dir}/арч" <<'EOF'
#!/usr/bin/env bash
set -euo pipefail

case "${1:-}" in
    трекер|tracker|archtracker)
        shift
        exec archtracker "$@"
        ;;
    ""|-h|--help|help)
        printf 'Usage: арч трекер\n'
        ;;
    *)
        printf 'Unknown command: арч %s\n' "$1" >&2
        printf 'Usage: арч трекер\n' >&2
        exit 2
        ;;
esac
EOF

chmod +x "${bin_dir}/archtracker" "${bin_dir}/арч"

printf 'Installed commands:\n'
printf '  archtracker\n'
printf '  арч трекер\n\n'
printf 'Make sure %s is in your PATH.\n' "$bin_dir"
