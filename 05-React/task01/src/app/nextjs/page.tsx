import TopicBlock from "@/components/TopicBlock";

export default function NextjsPage() {
  return (
    <TopicBlock
      imageSrc="/images/nextjs.jpeg"
      imageAlt="Ilustração de um bloco de servidor conectado por fluxos verdes a uma janela de navegador, representando Server e Client Components no Next.js"
      title="Estrutura do framework Next.js"
      backHref="/"
      preload
    >
      <p>
        O Next.js é um framework fullstack baseado em React (mantido pela
        Vercel) que oferece roteamento baseado em arquivos, otimização de assets
        e diferentes estratégias de renderização.
      </p>

      <div className="grid grid-cols-1 gap-4 pt-2 sm:grid-cols-2">
        <div className="space-y-2 rounded-lg border border-slate-700 bg-slate-900 p-4">
          <h2 className="text-lg font-semibold text-slate-50">App Router</h2>
          <p className="text-sm leading-relaxed">
            Modelo atual baseado na pasta{" "}
            <code className="font-mono text-emerald-400">app/</code>. Suporta
            layouts compartilhados (
            <code className="font-mono text-emerald-400">layout.tsx</code>),
            Suspense, Server Functions e React Server Components por padrão.
          </p>
        </div>

        <div className="space-y-2 rounded-lg border border-slate-700 bg-slate-900 p-4">
          <h2 className="text-lg font-semibold text-slate-50">Pages Router</h2>
          <p className="text-sm leading-relaxed">
            Modelo anterior baseado na pasta{" "}
            <code className="font-mono text-emerald-400">pages/</code>. A busca
            de dados no servidor é feita antes da renderização com funções como{" "}
            <code className="font-mono text-emerald-400">getStaticProps</code> e{" "}
            <code className="font-mono text-emerald-400">
              getServerSideProps
            </code>
            .
          </p>
        </div>
      </div>

      <div className="space-y-2 pt-2">
        <h2 className="text-lg font-semibold text-slate-50">
          Server Components vs Client Components
        </h2>
        <ul className="list-disc space-y-2 pl-5 text-sm sm:text-base">
          <li>
            <strong className="text-slate-50">
              Server Components (padrão no App Router):
            </strong>{" "}
            executam no servidor e seu código não é enviado para o navegador.
            Ideais para buscar dados direto em APIs ou bancos, usar segredos de
            servidor com segurança e reduzir o JavaScript enviado ao cliente.
          </li>
          <li>
            <strong className="text-slate-50">Client Components:</strong>{" "}
            declarados com{" "}
            <code className="font-mono text-emerald-400">
              &quot;use client&quot;
            </code>{" "}
            no topo do arquivo. Usados quando há necessidade de estado (
            <code className="font-mono text-emerald-400">useState</code>),
            efeitos (
            <code className="font-mono text-emerald-400">useEffect</code>),
            eventos (<code className="font-mono text-emerald-400">onClick</code>
            , <code className="font-mono text-emerald-400">onChange</code>) ou
            APIs do navegador (
            <code className="font-mono text-emerald-400">window</code>,{" "}
            <code className="font-mono text-emerald-400">localStorage</code>).
          </li>
        </ul>
      </div>
    </TopicBlock>
  );
}
