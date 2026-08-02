const { contextBridge } = require('electron');

// Minimal, hardened bridge — the renderer talks to the backend over plain
// fetch(), so the bridge only exposes app metadata (extend as needed).
contextBridge.exposeInMainWorld('feelbit', {
  platform: process.platform,
  versions: {
    electron: process.versions.electron,
    chrome: process.versions.chrome,
    node: process.versions.node,
  },
});
