const { app, BrowserWindow, shell } = require("electron");
const path = require("node:path");

function createWindow() {
  const window = new BrowserWindow({
    width: 1440,
    height: 900,
    minWidth: 800,
    minHeight: 600,
    title: "Inkling",
    webPreferences: {
      contextIsolation: true,
      nodeIntegration: false,
      sandbox: true
    }
  });

  window.webContents.setWindowOpenHandler(({ url }) => {
    try {
      if (new URL(url).origin === "https://discord.gg") {
        shell.openExternal(url).catch(error => console.error("Could not open Discord:", error));
      }
    } catch (error) {
      console.error("Could not open external link:", error);
    }
    return { action: "deny" };
  });
  window.loadFile(path.join(__dirname, "..", "inkling_free_digital_art_studio.html"));
}

app.whenReady().then(() => {
  createWindow();

  app.on("activate", () => {
    if (BrowserWindow.getAllWindows().length === 0) createWindow();
  });
});

app.on("window-all-closed", () => {
  if (process.platform !== "darwin") app.quit();
});
