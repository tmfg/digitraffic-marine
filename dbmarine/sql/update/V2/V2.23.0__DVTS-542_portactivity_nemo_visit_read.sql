DO $$
BEGIN
    IF EXISTS (SELECT FROM pg_roles WHERE rolname = 'portactivity') THEN
        GRANT SELECT ON TABLE public.pc2_visit TO portactivity;
    END IF;
END
$$;
