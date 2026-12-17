import { copyFile, mkdir } from "node:fs/promises";

await mkdir("www", { recursive: true });
await copyFile(
  "inkling_free_digital_art_studio.html",
  "www/index.html"
);
