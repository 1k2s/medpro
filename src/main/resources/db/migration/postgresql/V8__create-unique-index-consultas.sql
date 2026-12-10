create unique index uk_consultas_medico_horario
    on consultas (medico_id, data)
    where motivo_cancelamento is null;

create unique index uk_consultas_paciente_dia
    on consultas (paciente_id, (cast(data as date)))
    where motivo_cancelamento is null;
