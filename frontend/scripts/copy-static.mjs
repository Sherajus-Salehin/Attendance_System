import { cpSync, existsSync, mkdirSync } from "node:fs";
import { resolve } from "node:path";

const source = resolve("out");
const target = resolve("../src/main/resources/static");
if (!existsSync(source)) throw new Error("Next.js export folder 'out' was not generated.");
mkdirSync(target, { recursive: true });
cpSync(source, target, { recursive: true, force: true });
console.log(`Copied static frontend from ${source} to ${target}`);
