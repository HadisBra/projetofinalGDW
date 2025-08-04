document.addEventListener('DOMContentLoaded', function() {
    function addDeleteListener(selector, tipo, urlBase) {
        document.querySelectorAll(selector).forEach(function(btn) {
            btn.addEventListener('click', function(e) {
                e.preventDefault();
                const id = this.getAttribute('data-id');
                Swal.fire({
                    title: `Tem certeza que quer excluir ${tipo}?`,
                    text: "Você não poderá reverter isso!",
                    icon: 'warning',
                    showCancelButton: true,
                    confirmButtonColor: '#3085d6',
                    cancelButtonColor: '#d33',
                    confirmButtonText: 'Sim, deletar!',
                    cancelButtonText: 'Cancelar'
                }).then((result) => {
                    if (result.isConfirmed) {
                        window.location.href = urlBase + id;
                    }
                });
            });
        });
    }
    addDeleteListener('.btn-deletar-produto', 'produto', '/produto/deletar/');
    addDeleteListener('.btn-deletar-cliente', 'cliente', '/cliente/deletar/');
});