// Renders the markdown docs + research into styled A4 PDFs (light theme, matches the deck).
// Usage: node docs/build/build.mjs   (needs google-chrome; run `npm ci` in docs/build first)
import { marked } from "marked";
import fs from "node:fs";
import path from "node:path";
import { execFileSync } from "node:child_process";

const ROOT = path.resolve(path.dirname(new URL(import.meta.url).pathname), "../..");
const OUT = path.join(ROOT, "docs/pdf");
const TMP = path.join(ROOT, "docs/build/.html");
fs.mkdirSync(OUT, { recursive: true });
fs.mkdirSync(TMP, { recursive: true });

const FONT = path.join(ROOT, "deck/assets/fonts/PlusJakartaSans.ttf");
const CSS = `
@font-face{font-family:PJS;src:url(file://${FONT}) format("truetype");font-weight:200 800}
@page{size:A4;margin:18mm 16mm 20mm}
*{box-sizing:border-box}
body{font-family:Inter,"Noto Sans",sans-serif;color:#0F172A;font-size:10.5pt;line-height:1.6;-webkit-print-color-adjust:exact;print-color-adjust:exact}
h1,h2,h3,h4{font-family:PJS,Inter,sans-serif;letter-spacing:-.01em;line-height:1.2}
h1{font-size:26pt;font-weight:800;margin:0 0 10pt;padding-bottom:8pt;border-bottom:3px solid #0D9488}
h2{font-size:15pt;font-weight:800;margin:20pt 0 6pt;color:#0F766E}
h3{font-size:12pt;font-weight:800;margin:14pt 0 4pt}
h4{font-size:11pt;margin:10pt 0 4pt;color:#475569}
p,li{color:#1E293B}
a{color:#0D9488;text-decoration:none;word-break:break-all}
blockquote{margin:10pt 0;padding:8pt 12pt;background:#F0FDFA;border-left:4px solid #0D9488;border-radius:4pt;color:#134E4A}
blockquote p{margin:0;color:#134E4A}
table{border-collapse:collapse;width:100%;margin:8pt 0 12pt;font-size:9pt;page-break-inside:auto}
tr{page-break-inside:avoid}
th{background:#F1F5F9;text-align:left;font-weight:700;color:#334155}
th,td{border:1px solid #E2E8F0;padding:5pt 7pt;vertical-align:top}
code{font-family:"JetBrains Mono","DejaVu Sans Mono",monospace;font-size:8.6pt;background:#F1F5F9;padding:1pt 4pt;border-radius:3pt}
pre{background:#F8FAFC;border:1px solid #E2E8F0;border-radius:6pt;padding:10pt;overflow:hidden;white-space:pre-wrap;font-size:8pt;line-height:1.35}
pre code{background:none;padding:0}
hr{border:none;border-top:1px solid #E2E8F0;margin:16pt 0}
.cover{height:250mm;display:flex;flex-direction:column;justify-content:center;page-break-after:always}
.cover .k{font-size:11pt;letter-spacing:.2em;text-transform:uppercase;color:#0D9488;font-weight:800}
.cover .t{font-family:PJS;font-size:54pt;font-weight:800;letter-spacing:-.04em;margin-top:10pt}
.cover .t span{color:#0D9488}
.cover .s{font-size:14pt;color:#64748B;margin-top:6pt}
.cover .d{font-family:PJS;font-size:20pt;font-weight:800;margin-top:36pt}
.cover ol{font-size:12pt;margin-top:18pt;line-height:2}
.doc{page-break-before:always}
`;

const SECTIONS = [
  ["docs/01-ideation.md", "Ideation"],
  ["docs/02-product.md", "Product"],
  ["docs/03-architecture.md", "Architecture"],
  ["research/00-validation-notes.md", "Research index & validation"],
  ["research/01-cricket-competitors.md", "Research · Cricket competitors"],
  ["research/02-basketball-and-multisport-competitors.md", "Research · Basketball & multi-sport"],
  ["research/03-technical-feasibility.md", "Research · Technical feasibility"],
  ["research/04-market-data.md", "Research · Market data"],
  ["research/05-cricket-officiating.md", "Research · Cricket officiating"],
  ["research/06-volleyball.md", "Research · Volleyball"],
  ["research/07-basketball.md", "Research · Basketball"],
  ["research/08-multi-phone-system.md", "Research · Multi-phone system"],
  ["research/09-broadcast-experience.md", "Research · Broadcast experience"],
  ["research/10-training-and-market.md", "Research · Training and market"],
];

const render = (md) => marked.parse(md, { gfm: true });
const page = (title, body) =>
  `<!DOCTYPE html><html><head><meta charset="utf-8"><title>${title}</title><style>${CSS}</style></head><body>${body}</body></html>`;
const cover = (title, items) => `<section class="cover"><div class="k">iQOO Builders Cup 2026</div>
<div class="t">DS<span>S</span></div><div class="s">DRS for Street Sports — phones as the umpires, the net and the broadcast crew</div>
<div class="d">${title}</div>${items ? `<ol>${items.map((i) => `<li>${i}</li>`).join("")}</ol>` : ""}</section>`;

function pdf(name, html) {
  const h = path.join(TMP, name.replace(/\.pdf$/, ".html"));
  fs.writeFileSync(h, html);
  execFileSync("google-chrome", ["--headless=new", "--disable-gpu", "--no-pdf-header-footer",
    `--print-to-pdf=${path.join(OUT, name)}`, `file://${h}`], { stdio: "ignore" });
  console.log("wrote docs/pdf/" + name);
}

// one PDF per doc
for (const [file, title] of SECTIONS) {
  const md = fs.readFileSync(path.join(ROOT, file), "utf8");
  pdf(path.basename(file, ".md") + ".pdf", page(title, render(md)));
}
// combined handbook
const body = cover("Ideation, product, architecture & research", SECTIONS.map((s) => s[1])) +
  SECTIONS.map(([file]) => `<section class="doc">${render(fs.readFileSync(path.join(ROOT, file), "utf8"))}</section>`).join("");
pdf("DSS_Documentation.pdf", page("DSS — Documentation", body));
