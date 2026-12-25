document.addEventListener('DOMContentLoaded', () => {
    const track = document.querySelector('.carousel-track');
    const slides = Array.from(track.children);
    const dotsNav = document.querySelector('.carousel-nav');
    const dots = Array.from(dotsNav.children);
    let currentSlideIndex = 0;

    // Set up dot navigation
    function updateDots() {
        dots.forEach(dot => dot.classList.remove('active'));
        dots[currentSlideIndex].classList.add('active');
    }

    function moveToSlide(index) {
        const slideWidth = slides[0].getBoundingClientRect().width;
        track.style.transition = 'transform 0.5s ease'; // Ensure smooth transition
        track.style.transform = `translateX(-${slideWidth * index}px)`;
        currentSlideIndex = index;
        updateDots();
    }

    // Auto-slide every 5 seconds (with loop)
    let autoSlideInterval = setInterval(() => {
        const nextIndex = (currentSlideIndex + 1) % slides.length;
        moveToSlide(nextIndex);
    }, 5000);

    // Dot click event
    dots.forEach((dot, index) => {
        dot.addEventListener('click', () => {
            moveToSlide(index);
        });
    });

    // Swipe functionality
    let startPosX = 0;
    let endPosX = 0;

    track.addEventListener('touchstart', e => {
        startPosX = e.touches[0].clientX;
    });

    track.addEventListener('touchend', e => {
        endPosX = e.changedTouches[0].clientX;
        if (startPosX > endPosX + 50) {
            const nextIndex = (currentSlideIndex + 1) % slides.length;
            moveToSlide(nextIndex);
        } else if (startPosX < endPosX - 50) {
            const prevIndex = (currentSlideIndex - 1 + slides.length) % slides.length;
            moveToSlide(prevIndex);
        }
    });

    // Ensure that after the last slide, we jump back to the first slide smoothly and invisibly
    track.addEventListener('transitionend', () => {
        if (currentSlideIndex === slides.length - 1) {
            // After last slide, jump to first slide after 5 seconds (with almost invisible jump)
            setTimeout(() => {
                track.style.transition = 'none'; // Disable transition for instant jump
                moveToSlide(0);
                // After the jump, re-enable the transition for smooth movement
                setTimeout(() => {
                    track.style.transition = 'transform .5s ease';
                }, 20); // Small delay before re-enabling smooth transition
            }, 20); // Small delay after the last slide is shown
        }
    });
});
