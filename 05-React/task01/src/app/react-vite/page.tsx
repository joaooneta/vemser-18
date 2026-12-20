import TopicBlock from "@/components/TopicBlock";

export default function ReactVitePage() {
  return (
    <TopicBlock
      imageSrc="/images/react-vite.jpeg"
      imageAlt="Ilustração de um núcleo verde em formato de raio conectando painéis em árvore, representando React com Vite, React DOM e React Router"
      title="Estrutura do React puro em Vite"
      backHref="/"
      preload
    >
      <p>
        Em um projeto React criado com Vite, a aplicação funciona tipicamente
        como uma SPA (Single Page Application): existe um{" "}
        <code className="font-mono text-emerald-400">index.html</code> com um
        elemento raiz (<code className="font-mono text-emerald-400">#root</code>
        ) onde o JavaScript monta a árvore de componentes React no navegador.
      </p>

      <div className="space-y-2 pt-2">
        <h2 className="text-lg font-semibold text-slate-50">React DOM</h2>
        <p className="text-sm leading-relaxed sm:text-base">
          Enquanto o pacote{" "}
          <code className="font-mono text-emerald-400">react</code> define os
          componentes, hooks e regras da interface, o{" "}
          <code className="font-mono text-emerald-400">react-dom</code> é o
          adaptador para a web. Ele conecta a árvore virtual do React ao DOM
          real do navegador por meio de{" "}
          <code className="font-mono text-emerald-400">createRoot</code> (de{" "}
          <code className="font-mono text-emerald-400">react-dom/client</code>).
        </p>
      </div>

      <div className="space-y-2 pt-2">
        <h2 className="text-lg font-semibold text-slate-50">React Router</h2>
        <ul className="list-disc space-y-2 pl-5 text-sm sm:text-base">
          <li>
            <strong className="text-slate-50">Versão atual:</strong> React
            Router v8 (linha atual em 2026, com a série 8.5.x), que unificou o
            pacote em{" "}
            <code className="font-mono text-emerald-400">react-router</code> (e{" "}
            <code className="font-mono text-emerald-400">react-router/dom</code>
            ), removendo o antigo{" "}
            <code className="font-mono text-emerald-400">react-router-dom</code>
            .
          </li>
          <li>
            <strong className="text-slate-50">Aplicação:</strong> gerenciamento
            de rotas e navegação client-side no React sem recarregar a página
            inteira. Oferece três modos progressivos: declarativo, de dados (
            <code className="font-mono text-emerald-400">
              createBrowserRouter
            </code>
            , loaders e actions) e framework.
          </li>
          <li>
            <strong className="text-slate-50">
              Fabricante / Mantenedores:
            </strong>{" "}
            desenvolvido em modelo de governança aberta (Open Governance), dando
            continuidade ao trabalho da equipe do Remix (ligada à Shopify), que
            integrou os recursos do Remix v2 ao React Router a partir da v7.
          </li>
        </ul>
      </div>
    </TopicBlock>
  );
}
