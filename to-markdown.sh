#!/usr/bin/env bash
# 把所有源文件合并成一个 Markdown（默认输出到上级目录，避免把自身也打进去）
set -euo pipefail

src_dir="${1:-$(cd "$(dirname "$0")" && pwd)}"
src_dir="$(cd "$src_dir" && pwd)"
name="$(basename "$src_dir")"
out="${2:-$(dirname "$src_dir")/${name}-all.md}"
out_abs="$(cd "$(dirname "$out")" && pwd)/$(basename "$out")"

[[ -d "$src_dir" ]] || { echo "目录不存在: $src_dir" >&2; exit 1; }

mapfile -t files < <(
  find "$src_dir" -type f \
    \( -name '*.java' -o -name '*.md' -o -name '*.sh' -o -name '*.properties' \
       -o -name '*.json' -o -name '*.gradle' -o -name '*.txt' \
       -o -name '*.yml' -o -name '*.yaml' \) \
    -not -path '*/out/*' -not -path '*/build/*' -not -path '*/.git/*' \
    -not -path '*/node_modules/*' -not -path '*/target/*' |
  sort
)

merged=0
{
  printf '# %s · 源码合集\n\n' "$name"
  printf '> 由 `to-markdown.sh` 生成；共 %d 个文件。\n\n' "${#files[@]}"

  printf '## 文件清单\n\n'
  for f in "${files[@]}"; do
    [[ "$f" == "$out_abs" ]] && continue
    printf -- '- `%s`\n' "${f#"$src_dir"/}"
  done

  printf '\n---\n\n'
  for f in "${files[@]}"; do
    [[ "$f" == "$out_abs" ]] && continue
    rel="${f#"$src_dir"/}"
    case "${f##*.}" in
      java)       lang=java ;;
      md)         lang=markdown ;;
      sh)         lang=bash ;;
      properties) lang=properties ;;
      json)       lang=json ;;
      yml|yaml)   lang=yaml ;;
      gradle)     lang=groovy ;;
      *)          lang=text ;;
    esac
    printf '## %s\n\n```%s\n' "$rel" "$lang"
    cat "$f"
    printf '\n```\n\n'
    merged=$((merged + 1))
  done

  printf '> 共合并 %d 个文件。\n' "$merged"
} > "$out_abs"

echo "已生成: $out_abs（$merged 个文件）"
