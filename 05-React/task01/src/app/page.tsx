import Link from "next/link";
import TopicBlock from "@/components/TopicBlock";

const topics = [
  {
    title: "Transpilação TS → JS",
    description:
      "Como o TypeScript é verificado e convertido em JavaScript puro para rodar nos navegadores.",
    href: "/transpilacao",
  },
  {
    title: "React puro em Vite",
    description:
      "Estrutura de uma SPA com React DOM e React Router (versão, aplicação e mantenedores).",
    href: "/react-vite",
  },
  {
    title: "Framework Next.js",
    description:
      "App Router, Pages Router e a diferença entre Server Components e Client Components.",
    href: "/nextjs",
  },
];

export default function HomePage() {
  return (
    <div className="space-y-8">
      <TopicBlock
        imageSrc="/images/home-hero.jpeg"
        imageAlt="Ilustração em camadas representando a evolução de TypeScript e React até o Next.js"
        title="Next Mastery"
        preload
      >
        <p>
          O <strong>Next Mastery</strong> é um guia visual direto ao ponto para
          consultar fundamentos essenciais do desenvolvimento front-end moderno:
          da transpilação de TypeScript para JavaScript até a arquitetura de
          aplicações com React + Vite e Next.js.
        </p>
        <p>
          Escolha um dos tópicos abaixo (ou navegue pelo menu superior) para
          acessar o resumo ilustrado de cada tema.
        </p>
      </TopicBlock>

      <section aria-labelledby="topicos-heading" className="space-y-4">
        <h2
          id="topicos-heading"
          className="text-xl font-semibold tracking-tight text-slate-50"
        >
          Tópicos do guia
        </h2>

        <div className="grid grid-cols-1 gap-4 sm:grid-cols-3">
          {topics.map((topic) => (
            <article
              key={topic.href}
              className="flex flex-col justify-between rounded-xl border border-slate-700 bg-slate-800 p-4 sm:p-5"
            >
              <div className="space-y-2">
                <h3 className="text-base font-semibold text-slate-50">
                  {topic.title}
                </h3>
                <p className="text-sm leading-relaxed text-slate-300">
                  {topic.description}
                </p>
              </div>

              <Link
                href={topic.href}
                className="mt-4 inline-block w-fit py-1 text-sm font-semibold text-emerald-500 transition-colors hover:text-emerald-400"
              >
                Acessar tópico
              </Link>
            </article>
          ))}
        </div>
      </section>
    </div>
  );
}
