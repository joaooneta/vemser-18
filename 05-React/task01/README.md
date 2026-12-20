# Next Mastery

Guia visual e direto ao ponto sobre fundamentos do desenvolvimento front-end moderno — da transpilação de TypeScript para JavaScript até a arquitetura de aplicações com React + Vite e Next.js.

## Objetivo Geral

Consolidar, em formato de documentação técnica enxuta, uma entrega de estágio cumprindo estritamente os requisitos propostos: uso de Next.js com App Router, estilização em Tailwind CSS, navegação entre no mínimo 4 rotas via componente `Link`, criação de componentes reutilizáveis (`Header` e `Footer`) e passagem de `props`.

## Especificações Técnicas

- **Framework:** Next.js (App Router) com TypeScript
- **Estilização:** Tailwind CSS (abordagem **mobile-first**)
- **Componentes reutilizáveis (`src/components/`):**
  - `Header`: navegação global via `next/link`, recebendo `title` e `links` via props.
  - `Footer`: rodapé institucional recebendo `author` e `year` via props.
  - `TopicBlock`: bloco de conteúdo reutilizável (imagem otimizada com `next/image`, título, descrição via `children` e link opcional de retorno), recebendo props para padronizar todas as páginas.
- **Rotas (`src/app/`):**
  - `/` — Visão geral da aplicação e atalhos para os tópicos.
  - `/transpilacao` — Processo de transpilação de TypeScript para JavaScript, ferramentas (`tsc`, SWC, esbuild, Babel) e exemplo comparativo.
  - `/react-vite` — Estrutura de SPA em React com Vite, papel do React DOM e React Router (v8, modos de aplicação e governança aberta).
  - `/nextjs` — Comparativo entre App Router e Pages Router, além de Server Components e Client Components.
- **Mídia e performance:** imagens estáticas locais em `public/images/` (`.jpeg`), exibidas com `next/image`, `sizes` responsivos e `preload` no banner principal acima da dobra.

## Escolhas de Interface e Acessibilidade

- **Conceito visual:** portal de documentação técnica focado em leitura e escaneabilidade, evitando redundância entre o menu superior, a Home e o rodapé.
- **Paleta de cores (Emerald Slate — WCAG AA):**

| Papel                                   | Classe Tailwind | Hex       |
| :-------------------------------------- | :-------------- | :-------- |
| Fundo principal                         | `slate-900`     | `#0F172A` |
| Superfícies (`Header`, `Footer`, cards) | `slate-800`     | `#1E293B` |
| Bordas                                  | `slate-700`     | `#334155` |
| Títulos                                 | `slate-50`      | `#F8FAFC` |
| Texto corrido                           | `slate-300`     | `#CBD5E1` |
| Destaques e links                       | `emerald-500`   | `#10B981` |
| Hover e foco (`:focus-visible`)         | `emerald-400`   | `#34D399` |

- **Tipografia:** `Inter` (textos) e `JetBrains Mono` (trechos de código) carregadas via `next/font/google`, com largura de leitura limitada (`max-w-[65ch]`) e espaçamento confortável.
- **Layout responsivo (mobile-first):** navegação e grids configurados em coluna única no mobile, expandindo com breakpoints (`sm:`), e blocos de código com `whitespace-pre-wrap break-words` para evitar rolagem horizontal inacessível por teclado.
- **Acessibilidade:** contraste mínimo WCAG AA, navegação semântica (`header`, `nav`, `main`, `article`, `footer`), textos alternativos descritivos nas imagens e indicador de foco visível (`:focus-visible`) em `emerald-400`.

## Como Executar

```bash
npm install
npm run dev
```

Para validar o build de produção:

```bash
npm run build
npm run start
```
