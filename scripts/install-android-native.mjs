import { copyFile, mkdir } from "node:fs/promises";

const source = "native/android";
const destination = "android/app/src/main/java/com/mamzhoe/inkling";

await mkdir(destination, { recursive: true });
await Promise.all(
  ["MainActivity.java", "InklingImageSaver.java"].map(file =>
    copyFile(`${source}/${file}`, `${destination}/${file}`)
  )
);
