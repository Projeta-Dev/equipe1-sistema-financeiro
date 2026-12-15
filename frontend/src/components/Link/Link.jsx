import { navigate } from "../../app/router.js";

export default function Link({ to, ...props }) {
  function handleClick(event) {
    // Ctrl/Cmd+clique continua abrindo em nova aba
    if (event.button !== 0 || event.ctrlKey || event.metaKey || event.shiftKey)
      return;
    event.preventDefault();
    navigate(to);
  }
  return <a href={to} onClick={handleClick} {...props} />;
}
