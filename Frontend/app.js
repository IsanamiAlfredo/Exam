$(document).ready(function () {
    const API_URL = 'http://localhost:8080/api';
    let dataTable;

    $('#login-form').on('submit', function (e) {
        e.preventDefault();
        const $btn = $(this).find('button[type="submit"]');
        const originalText = $btn.text();

        $btn.prop('disabled', true).text('Verificando...');

        const credentials = {
            username: $('#username').val(),
            password: $('#password').val()
        };

        $.ajax({
            url: `${API_URL}/login`,
            type: 'POST',
            contentType: 'application/json',
            data: JSON.stringify(credentials),
            success: function (response) {
                $('#login-section').hide();
                $('#dashboard-section').fadeIn();

                $('#user-welcome').text(`¡Bienvenido, ${response.nombre}!`);

                const nombreCompleto = `${response.nombre} ${response.apellidoPaterno} ${response.apellidoMaterno}`;
                $('#perfil-nombre-titulo').text(nombreCompleto);
                $('#perfil-rol-badge').text(response.tipoUsuario);
                $('#perfil-nombre').val(nombreCompleto);
                $('#perfil-username').val(response.username);
                $('#perfil-estatus').val(response.estatus);

                $('#seccion-usuarios').show();
                $('#seccion-inicio, #seccion-perfil').hide();

                $('.sidebar-item').removeClass('active');
                $('.sidebar-item:eq(1)').addClass('active');
                $('#titulo-seccion').text('Gestión de Usuarios');

                initDataTable();
                $btn.prop('disabled', false).text(originalText);
            },
            error: function () {
                $('#login-error').text('Credenciales incorrectas').removeClass('d-none');
                $btn.prop('disabled', false).text(originalText);
            }
        });
    });

    $('#btn-logout').on('click', function () {
        $('#dashboard-section').hide();
        $('#login-section').fadeIn();
        $('#login-form')[0].reset();
        $('#login-error').addClass('d-none');
        if (dataTable) dataTable.destroy();
    });

    $('.sidebar-item').on('click', function () {
        $('.sidebar-item').removeClass('active');
        $(this).addClass('active');

        const opcion = $(this).find('span').text().trim();
        $('#seccion-inicio, #seccion-usuarios, #seccion-perfil').hide();

        if (opcion === 'Inicio') {
            $('#seccion-inicio').fadeIn();
            $('#titulo-seccion').text('Panel de Control');
        } else if (opcion === 'Usuarios') {
            $('#seccion-usuarios').fadeIn();
            $('#titulo-seccion').text('Gestión de Usuarios');
            if (dataTable) dataTable.columns.adjust();
        } else if (opcion === 'Perfil') {
            $('#seccion-perfil').fadeIn();
            $('#titulo-seccion').text('Mi Perfil');
        }

        if ($(window).width() <= 991) {
            $('.sidebar').removeClass('open');
        }
    });

    $('#btn-toggle-sidebar').on('click', function () {
        $('.sidebar').toggleClass('open');
    });

    function initDataTable() {
        dataTable = $('#usuarios-table').DataTable({
            ordering: false,
            pageLength: 13,
            scrollCollapse: true,
            dom: 'frtip',
            ajax: {
                url: `${API_URL}/usuarios`,
                dataSrc: '',
                cache: false
            },
            columns: [
                { data: 'id' },
                { data: 'clave' },
                { data: 'tipo' },
                { data: 'nombre' },
                { data: 'apellidoPaterno' },
                { data: 'apellidoMaterno' },
                { data: 'username' },
                { data: 'tipoUsuario' },
                { data: 'fechaInicioSesion' },
                { data: 'fechaFinSesion' },
                { data: 'tiempoEnLinea' },
                { data: 'estatus' }
            ],
            language: {
                url: '//cdn.datatables.net/plug-ins/1.13.6/i18n/es-ES.json'
            },
            initComplete: function () {
                var $filter = $('#usuarios-table_filter');
                if ($('#table-left-controls').length && $filter.length) {
                    $('#table-left-controls').append($filter);
                    $filter.find('label').contents().filter(function () {
                        return this.nodeType === 3;
                    }).remove();
                    $filter.find('input')
                        .attr('placeholder', 'Buscar usuario...')
                        .addClass('form-control');
                }
            }
        });
    }

    $('#filtro-tipo').on('change', function () {
        dataTable.column(7).search($(this).val()).draw();
    });

    $('#btn-refresh').on('click', function () {
        if (dataTable) {
            const $btn = $(this);
            const originalText = $btn.text();

            $btn.prop('disabled', true).text('Cargando...');

            $('#filtro-tipo').val('');
            dataTable.search('').columns().search('');

            dataTable.ajax.reload(function () {
                $btn.prop('disabled', false).text(originalText);
            }, true);
        }
    });
});