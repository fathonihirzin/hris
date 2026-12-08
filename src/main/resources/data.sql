INSERT INTO hris_sc.competencies (name) VALUES
                                            ('Springboot'),
                                            ('ReactJS'),
                                            ('NodeJS'),
                                            ('Java'),
                                            ('PostgreSQL')
    ON CONFLICT (name) DO NOTHING;