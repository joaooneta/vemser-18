const htmlEl = document.documentElement;
const btnIncrease = document.getElementById("btn-font-increase");
const btnDecrease = document.getElementById("btn-font-decrease");
const btnContrast = document.getElementById("btn-contrast");
const btnImgFilter = document.getElementById("btn-img-filter");
const bannerImg = document.getElementById("banner-img");
const yearSpan = document.getElementById("current-year");

if (yearSpan) {
  yearSpan.textContent = new Date().getFullYear();
}

let currentScale = 1;

btnIncrease?.addEventListener("click", () => {
  if (currentScale < 1.3) {
    currentScale = Math.round((currentScale + 0.1) * 10) / 10;
    htmlEl.style.setProperty("--font-scale", currentScale);
  }
});

btnDecrease?.addEventListener("click", () => {
  if (currentScale > 0.9) {
    currentScale = Math.round((currentScale - 0.1) * 10) / 10;
    htmlEl.style.setProperty("--font-scale", currentScale);
  }
});

btnContrast?.addEventListener("click", () => {
  const active = htmlEl.classList.toggle("high-contrast");
  btnContrast.setAttribute("aria-pressed", String(active));
});

btnImgFilter?.addEventListener("click", () => {
  const active = bannerImg?.classList.toggle("hero__image--filtered");
  btnImgFilter.setAttribute("aria-pressed", String(Boolean(active)));
});
