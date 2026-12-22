const header = document.querySelector('.site-header');
const toggle = document.querySelector('.nav-toggle');
const navLinks = document.querySelector('.nav-links');
const progress = document.querySelector('.scroll-progress');
const prefersReduced = window.matchMedia('(prefers-reduced-motion: reduce)').matches;

function updateHeader() {
    if (!header) return;
    header.classList.toggle('scrolled', window.scrollY > 20);
}

function updateProgress() {
    if (!progress) return;
    const scrollable = document.documentElement.scrollHeight - window.innerHeight;
    const ratio = scrollable > 0 ? Math.min(1, Math.max(0, window.scrollY / scrollable)) : 0;
    progress.style.transform = `scaleX(${ratio})`;
}

window.addEventListener('scroll', () => {
    updateHeader();
    updateProgress();
}, { passive: true });
updateHeader();
updateProgress();

if (toggle && navLinks) {
    toggle.addEventListener('click', () => {
        const isOpen = navLinks.classList.toggle('open');
        toggle.setAttribute('aria-expanded', String(isOpen));
        toggle.classList.toggle('open', isOpen);
    });

    navLinks.querySelectorAll('a').forEach((link) => {
        link.addEventListener('click', () => {
            navLinks.classList.remove('open');
            toggle.classList.remove('open');
            toggle.setAttribute('aria-expanded', 'false');
        });
    });
}

const revealItems = document.querySelectorAll('.reveal');
const revealDirections = ['left', 'right', 'scale'];

revealItems.forEach((item, index) => {
    if (!item.hasAttribute('data-reveal')) {
        item.setAttribute('data-reveal', revealDirections[index % revealDirections.length]);
    }
});

if (prefersReduced) {
    revealItems.forEach((item) => item.classList.add('is-visible'));
} else if ('IntersectionObserver' in window) {
    const observer = new IntersectionObserver((entries) => {
        entries.forEach((entry) => {
            if (entry.isIntersecting) {
                entry.target.classList.add('is-visible');
                observer.unobserve(entry.target);
            }
        });
    }, { threshold: 0.12, rootMargin: '0px 0px -40px 0px' });

    revealItems.forEach((item) => observer.observe(item));
} else {
    revealItems.forEach((item) => item.classList.add('is-visible'));
}

const sections = document.querySelectorAll('section[id]');
const navAnchors = document.querySelectorAll('.nav-links a[href^="#"]');

function updateActiveLink() {
    let currentId = '';
    sections.forEach((section) => {
        const top = section.offsetTop - 120;
        if (window.scrollY >= top) {
            currentId = section.getAttribute('id');
        }
    });
    navAnchors.forEach((anchor) => {
        anchor.classList.toggle('active', anchor.getAttribute('href') === `#${currentId}`);
    });
}

window.addEventListener('scroll', updateActiveLink, { passive: true });
updateActiveLink();

if (!prefersReduced) {
    const hero = document.querySelector('.hero');
    const halo = document.querySelector('.hero-halo');
    const photo = document.querySelector('.hero-photo');

    if (hero && (halo || photo)) {
        let frame = null;
        hero.addEventListener('pointermove', (event) => {
            if (frame) return;
            frame = window.requestAnimationFrame(() => {
                const rect = hero.getBoundingClientRect();
                const x = (event.clientX - rect.left) / rect.width - 0.5;
                const y = (event.clientY - rect.top) / rect.height - 0.5;
                if (halo) halo.style.transform = `translate3d(${x * 28}px, ${y * 20}px, 0)`;
                if (photo) photo.style.transform = `translate3d(${x * -10}px, ${y * -8}px, 0)`;
                frame = null;
            });
        });

        hero.addEventListener('pointerleave', () => {
            if (halo) halo.style.transform = '';
            if (photo) photo.style.transform = '';
        });
    }
}
