#!/usr/bin/env python3
import re
import sys
from pathlib import Path

# Heuristics:
# - Remove KDoc/Javadoc blocks (/** ... */) that are short and generic:
#   * <= 4 non-empty lines inside
#   * No URLs
#   * Don't contain keywords that suggest real docs: (param, return, @, http, https)
#   * Do remove common template comments like "Main screen", "Content component", "Formats numbers...", "ViewModel for..."
# - Remove single-line section labels: // Header, // Input section, // Content section, // Thumbnail, // Video title, etc.
# - Keep legal/TOS disclaimers (contain EDUCATIONAL PURPOSE, TERMS OF SERVICE, WARNING, YouTube) — we DO NOT delete those

SECTION_LABELS = {
    'header','input section','content section','thumbnail','video title','release date',
    'duration info','channel info','stats row','description','additional info','stat card component',
    'info row component','expandable description card component','formats numbers','ui state for',
    'content component','main screen','viewmodel for','request body','response models','data class representing',
    'example local unit test','instrumented test','response wrapper'
}

GENERIC_PATTERNS = [
    re.compile(r"\bmain screen\b", re.I),
    re.compile(r"\bcontent component\b", re.I),
    re.compile(r"\bstat card component\b", re.I),
    re.compile(r"\binfo row component\b", re.I),
    re.compile(r"\bexpandable description card component\b", re.I),
    re.compile(r"\bformats? numbers?\b", re.I),
    re.compile(r"\bviewmodel for\b", re.I),
    re.compile(r"\bresponse (models?|wrapper)\b", re.I),
    re.compile(r"\bdata class representing\b", re.I),
    re.compile(r"\binstrumented test\b", re.I),
    re.compile(r"\bexample local unit test\b", re.I),
]

KEEP_KEYWORDS = ("http://", "https://", "@", "param", "return")
LEGAL_KEYWORDS = ("educational purpose", "terms of service", "warning", "youtube")


def is_legal_disclaimer(text: str) -> bool:
    t = text.lower()
    return any(k in t for k in LEGAL_KEYWORDS)


def should_strip_kdoc_block(block_text: str) -> bool:
    if is_legal_disclaimer(block_text):
        return False
    if any(k in block_text.lower() for k in ("todo:")):
        # If someone left a TODO, we keep it (developer intent)
        return False
    # Must not contain keep keywords
    if any(k in block_text.lower() for k in KEEP_KEYWORDS):
        return False
    # Count non-empty lines inside the block
    inner = [ln.strip(" *\t") for ln in block_text.splitlines()]
    inner_non_empty = [ln for ln in inner if ln and not ln.startswith("/*") and not ln.startswith("*/")]
    if len(inner_non_empty) > 4:
        return False
    content = " ".join(inner_non_empty)
    # Generic phrases
    if any(p.search(content) for p in GENERIC_PATTERNS):
        return True
    # Very short, generic looking comments
    if len(content) <= 120:
        return True
    return False


def strip_section_label_comment(line: str) -> str:
    m = re.match(r"(\s*)//\s*(.+)$", line)
    if not m:
        return line
    indent, body = m.groups()
    # Lowercase for matching
    body_l = body.strip().lower()
    # Skip if the comment contains URLs or TODO
    if any(k in body_l for k in ("http://", "https://", "todo")):
        return line
    # Skip if looks like code commented out (has parentheses or =)
    if any(ch in body for ch in ("(", ")", "=", ":", ";")):
        return line
    # If it's a simple 1-4 word label, or matches known section labels, drop it
    words = re.findall(r"[a-zA-Z]+", body_l)
    if (0 < len(words) <= 5 and len(body) <= 40) or any(lbl in body_l for lbl in SECTION_LABELS):
        return indent + "\n"
    return line


def process_text(text: str) -> str:
    # Remove candidate KDoc/Javadoc blocks
    def replace_block(m):
        block = m.group(0)
        return "" if should_strip_kdoc_block(block) else block

    text = re.sub(r"/\*\*[\s\S]*?\*/", replace_block, text, flags=re.M)

    # Remove single-line fluff comments
    new_lines = []
    for line in text.splitlines(True):
        new_lines.append(strip_section_label_comment(line))
    return "".join(new_lines)


def process_file(path: Path) -> bool:
    original = path.read_text(encoding="utf-8")
    updated = process_text(original)
    if updated != original:
        path.write_text(updated, encoding="utf-8")
        return True
    return False


def main(root: Path):
    changed = 0
    for p in root.rglob("*.kt"):
        # Skip build/generated
        if any(part in {"build", "generated"} for part in p.parts):
            continue
        if process_file(p):
            changed += 1
    print(f"Updated {changed} files")

if __name__ == "__main__":
    root = Path(sys.argv[1]) if len(sys.argv) > 1 else Path.cwd().parent
    main(root)
