const API_URL = "https://dog.ceo/api/breeds/image/random";
const WHATSAPP_PHONE = "5551999999999";
const PETS_COUNT = 6;

const PET_PROFILES = [
  { name: "Pipoca", slot: "Hoje, 14:00 - 15:00", price: "R$ 35 / 1h" },
  { name: "Thor", slot: "Hoje, 15:30 - 16:30", price: "R$ 40 / 1h" },
  { name: "Mel", slot: "Hoje, 17:00 - 18:00", price: "R$ 35 / 1h" },
  { name: "Bento", slot: "Amanhã, 09:00 - 10:00", price: "R$ 30 / 1h" },
  { name: "Amora", slot: "Amanhã, 10:30 - 11:30", price: "R$ 40 / 1h" },
  { name: "Max", slot: "Amanhã, 16:00 - 17:00", price: "R$ 35 / 1h" },
];

const dom = {
  grid: document.getElementById("pet-grid"),
  status: document.getElementById("status-msg"),
  btnRefresh: document.getElementById("btn-refresh"),
  btnContrast: document.getElementById("btn-contrast"),
  btnFontDec: document.getElementById("btn-font-dec"),
  btnFontReset: document.getElementById("btn-font-reset"),
  btnFontInc: document.getElementById("btn-font-inc"),
};

const a11yState = {
  fontScale: Number(localStorage.getItem("pet_font_scale")) || 100,
  highContrast: localStorage.getItem("pet_high_contrast") === "true",
};

function applyA11y() {
  document.documentElement.style.setProperty(
    "--font-size-base",
    `${a11yState.fontScale}%`,
  );
  document.body.classList.toggle("page--high-contrast", a11yState.highContrast);
  dom.btnContrast.setAttribute("aria-pressed", String(a11yState.highContrast));

  localStorage.setItem("pet_font_scale", String(a11yState.fontScale));
  localStorage.setItem("pet_high_contrast", String(a11yState.highContrast));
}

function announce(message) {
  dom.status.textContent = message;
}

dom.btnFontInc.addEventListener("click", () => {
  if (a11yState.fontScale < 130) {
    a11yState.fontScale += 10;
    applyA11y();
    announce(`Tamanho da fonte aumentado para ${a11yState.fontScale}%`);
  }
});

dom.btnFontDec.addEventListener("click", () => {
  if (a11yState.fontScale > 90) {
    a11yState.fontScale -= 10;
    applyA11y();
    announce(`Tamanho da fonte reduzido para ${a11yState.fontScale}%`);
  }
});

dom.btnFontReset.addEventListener("click", () => {
  a11yState.fontScale = 100;
  applyA11y();
  announce("Tamanho da fonte restaurado para o padrão");
});

dom.btnContrast.addEventListener("click", () => {
  a11yState.highContrast = !a11yState.highContrast;
  applyA11y();
  announce(
    a11yState.highContrast
      ? "Modo alto contraste ativado"
      : "Modo alto contraste desativado",
  );
});

function extractBreedFromUrl(imageUrl) {
  const match = imageUrl.match(/\/breeds\/([^/]+)\//);
  if (!match) return "Sem raça definida";
  return match[1].split("-").reverse().join(" ");
}

function buildWhatsAppUrl(petName, breed, slot) {
  const text = `Olá! Gostaria de alugar 1 hora de passeio com o pet *${petName}* (${breed}) no horário: *${slot}*.`;
  return `https://wa.me/${WHATSAPP_PHONE}?text=${encodeURIComponent(text)}`;
}

async function fetchSingleDog() {
  const response = await fetch(API_URL);
  if (!response.ok) {
    throw new Error(`Erro HTTP: ${response.status}`);
  }
  const data = await response.json();
  if (data.status !== "success") {
    throw new Error("Falha no retorno da Dog API");
  }
  return data.message;
}

function createPetCard(pet, index) {
  const article = document.createElement("article");
  article.className = "pet-card";

  const loadingAttr = index < 2 ? "eager" : "lazy";
  const whatsappHref = buildWhatsAppUrl(pet.name, pet.breed, pet.slot);

  article.innerHTML = `
    <div class="pet-card__media">
      <img
        class="pet-card__img"
        src="${pet.image}"
        alt="Foto do cachorro ${pet.name}, da raça ${pet.breed}"
        width="400"
        height="300"
        loading="${loadingAttr}"
        decoding="async"
      >
    </div>
    <div class="pet-card__body">
      <div class="pet-card__header">
        <h3 class="pet-card__name">${pet.name}</h3>
        <span class="pet-card__price">${pet.price}</span>
      </div>
      <p class="pet-card__breed">Raça: ${pet.breed}</p>
      <p class="pet-card__slot"><strong>Horário:</strong> ${pet.slot}</p>
      <div class="pet-card__footer">
        <a
          class="btn btn--whatsapp"
          href="${whatsappHref}"
          target="_blank"
          rel="noopener noreferrer"
          aria-label="Alugar horário com ${pet.name} pelo WhatsApp"
        >
          Alugar pelo WhatsApp
        </a>
      </div>
    </div>
  `;

  return article;
}

async function loadPets() {
  dom.btnRefresh.disabled = true;
  announce("Carregando cães disponíveis...");

  try {
    const requests = Array.from({ length: PETS_COUNT }, () => fetchSingleDog());
    const images = await Promise.all(requests);

    const fragment = document.createDocumentFragment();

    images.forEach((imageUrl, idx) => {
      const profile = PET_PROFILES[idx % PET_PROFILES.length];
      const petData = {
        ...profile,
        image: imageUrl,
        breed: extractBreedFromUrl(imageUrl),
      };
      fragment.appendChild(createPetCard(petData, idx));
    });

    dom.grid.replaceChildren(fragment);
    announce(`${PETS_COUNT} cães carregados e prontos para agendamento.`);
  } catch (error) {
    const errorBox = document.createElement("div");
    errorBox.className = "error-box";
    errorBox.setAttribute("role", "alert");

    const errorText = document.createElement("p");
    errorText.textContent =
      "Não foi possível carregar os cães disponíveis no momento.";

    const retryBtn = document.createElement("button");
    retryBtn.type = "button";
    retryBtn.className = "btn btn--secondary";
    retryBtn.textContent = "Tentar novamente";
    retryBtn.addEventListener("click", loadPets);

    errorBox.append(errorText, retryBtn);
    dom.grid.replaceChildren(errorBox);
    announce("Erro ao carregar os cães.");
  } finally {
    dom.btnRefresh.disabled = false;
  }
}

dom.btnRefresh.addEventListener("click", loadPets);

applyA11y();
loadPets();
