<?php

namespace Database\Seeders;

use App\Models\Job;
use App\Models\User;
use Illuminate\Database\Seeder;
use Illuminate\Support\Facades\Hash;

class DatabaseSeeder extends Seeder
{
    public function run(): void
    {
        // Créer un utilisateur de test
        User::create([
            'name' => 'Test User',
            'email' => 'test@example.com',
            'password' => Hash::make('password'),
            'phone' => '0123456789',
        ]);

        // Créer des offres d'emploi de test
        $jobs = [
            [
                'title' => 'Développeur Android Senior',
                'company' => 'Tech Corp',
                'location' => 'Paris, France',
                'description' => 'Nous recherchons un développeur Android expérimenté pour rejoindre notre équipe. Vous serez responsable du développement et de la maintenance de nos applications mobiles.',
                'salary' => '50 000 - 70 000 €',
                'type' => 'full-time',
                'requirements' => 'Minimum 5 ans d\'expérience en développement Android, maîtrise de Kotlin, connaissance de Jetpack Compose.',
                'posted_date' => now(),
                'deadline' => now()->addDays(30),
            ],
            [
                'title' => 'Développeur Backend Laravel',
                'company' => 'StartupXYZ',
                'location' => 'Lyon, France',
                'description' => 'Rejoignez notre équipe backend pour développer des APIs robustes et scalables avec Laravel.',
                'salary' => '45 000 - 65 000 €',
                'type' => 'full-time',
                'requirements' => 'Expérience avec Laravel, MySQL, REST APIs, connaissance de Docker.',
                'posted_date' => now(),
                'deadline' => now()->addDays(25),
            ],
            [
                'title' => 'Designer UI/UX',
                'company' => 'Creative Agency',
                'location' => 'Remote',
                'description' => 'Nous cherchons un designer créatif pour concevoir des interfaces utilisateur modernes et intuitives.',
                'salary' => '40 000 - 55 000 €',
                'type' => 'full-time',
                'requirements' => 'Portfolio solide, maîtrise de Figma, Adobe XD, expérience en design mobile.',
                'posted_date' => now(),
                'deadline' => now()->addDays(20),
            ],
            [
                'title' => 'Développeur Full Stack',
                'company' => 'Digital Solutions',
                'location' => 'Marseille, France',
                'description' => 'Poste de développeur full stack pour travailler sur des projets variés avec des technologies modernes.',
                'salary' => '48 000 - 68 000 €',
                'type' => 'full-time',
                'requirements' => 'React, Node.js, PostgreSQL, expérience en développement agile.',
                'posted_date' => now(),
                'deadline' => now()->addDays(35),
            ],
            [
                'title' => 'Chef de Projet IT',
                'company' => 'Enterprise Inc',
                'location' => 'Toulouse, France',
                'description' => 'Gestion de projets IT complexes, coordination d\'équipes techniques, suivi des délais et budgets.',
                'salary' => '55 000 - 75 000 €',
                'type' => 'full-time',
                'requirements' => 'Certification PMP, expérience en gestion de projets IT, excellentes compétences en communication.',
                'posted_date' => now(),
                'deadline' => now()->addDays(28),
            ],
        ];

        foreach ($jobs as $job) {
            Job::create($job);
        }
    }
}

