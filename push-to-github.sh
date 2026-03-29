#!/bin/bash
# ─────────────────────────────────────────────────────────────
# push-to-github.sh
# Run this once to create the GitHub repo and push everything.
# Requires: git + GitHub CLI (gh) installed and authenticated.
# Install gh: https://cli.github.com
# ─────────────────────────────────────────────────────────────

set -e

REPO_NAME="mastering-claude-code"
DESCRIPTION="End-to-end Claude Code course for Spring Boot developers — 7 modules, hands-on exercises, Petstore starter project"

echo "🔍 Checking prerequisites..."
command -v gh  >/dev/null 2>&1 || { echo "❌ GitHub CLI (gh) not found. Install from https://cli.github.com"; exit 1; }
command -v git >/dev/null 2>&1 || { echo "❌ git not found."; exit 1; }
gh auth status  >/dev/null 2>&1 || { echo "❌ Not logged into GitHub CLI. Run: gh auth login"; exit 1; }

echo "✅ Prerequisites OK"

# Get GitHub username
GH_USER=$(gh api user --jq '.login')
echo "👤 GitHub user: $GH_USER"

# Create repo on GitHub
echo "📦 Creating repository $REPO_NAME..."
gh repo create "$REPO_NAME" \
  --public \
  --description "$DESCRIPTION" \
  --confirm 2>/dev/null || echo "ℹ️  Repo may already exist, continuing..."

# Set remote and push
git config user.email "${GH_USER}@users.noreply.github.com" 2>/dev/null || true
git config user.name "$GH_USER" 2>/dev/null || true

git branch -M main
git remote remove origin 2>/dev/null || true
git remote add origin "https://github.com/${GH_USER}/${REPO_NAME}.git"

echo "🚀 Committing and pushing..."
git add -A
git commit -m "feat: initial course structure — 7 modules, Petstore starter, exercises" 2>/dev/null || echo "Nothing new to commit"
git push -u origin main

echo ""
echo "✅ Done! Your repo is live at:"
echo "   https://github.com/${GH_USER}/${REPO_NAME}"
