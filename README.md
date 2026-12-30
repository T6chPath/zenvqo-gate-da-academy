# Zenvqo GATE DA Academy

A responsive offline-first GATE DA 2027 learning website. The GitHub Pages edition contains the complete browser-only learning application; all content, progress recording, revision, assessments and visualizations run without a server. Python and SQL labs use a restricted offline interpreter on GitHub Pages.

## Deploy to GitHub Pages

1. Create a repository named `zenvqo-gate-da-academy` in your GitHub account, choosing the access visibility you intend.
2. Upload the contents of this folder (not the outer folder) to the root of the repository's `main` branch. Ensure `index.html` is at the root.
3. Open **Settings → Pages**, select **Deploy from a branch**, select `main` and `/ (root)`, then save.
4. After the deployment finishes, visit the URL shown by GitHub Pages.

GitHub Pages serves static content. It cannot run the optional FastAPI service included in the separate full editable source project. Progress stays in each visitor's browser; there is no cloud synchronization. The website is independent of the official exam organization.
